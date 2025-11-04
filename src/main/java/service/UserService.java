package service;

import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import dto.AuthResponse;
import dto.LoginDto;
import dto.RegisterDto;
import enums.Role;
import jakarta.transaction.Transactional;
import model.User;
import repository.UserRepository;
import security.JwtService;

@Service
public class UserService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final AuthenticationManager authManager;
  private final JwtService jwtService;

  public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder,
                     AuthenticationManager authManager, JwtService jwtService) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
    this.authManager = authManager;
    this.jwtService = jwtService;
  }

  @Transactional
  public void register(RegisterDto dto) {
    if (userRepository.existsByEmail(dto.getEmail()))
      throw new IllegalArgumentException("Email già registrata");

    User u = new User();
    u.setEmail(dto.getEmail());
    u.setPassword(passwordEncoder.encode(dto.getPassword()));
    u.setRole(Role.BASIC);
    u.setPaid(false);
    userRepository.save(u);
  }

  public AuthResponse login(LoginDto dto) {
    Authentication auth = authManager.authenticate(
        new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword())
    );
    var user = userRepository.findByEmail(dto.getEmail()).orElseThrow();
    String token = jwtService.generateToken(
        user.getEmail(),
        Map.of("role", user.getRole().name(), "paid", user.isPaid())
    );
    return new AuthResponse(token, user.getEmail(), user.isPaid(), user.getRole().name());
  }
}
