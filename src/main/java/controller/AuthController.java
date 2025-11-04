package controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dto.AuthResponse;
import dto.LoginDto;
import dto.RegisterDto;
import security.JwtAuthFilter.AuthedUser;
import service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final UserService userService;
  public AuthController(UserService userService) { this.userService = userService; }

  @PostMapping("/register")
  public ResponseEntity<?> register(@Validated @RequestBody RegisterDto dto) {
    userService.register(dto);
    return ResponseEntity.ok().build();
  }

  @PostMapping("/login")
  public ResponseEntity<AuthResponse> login(@Validated @RequestBody LoginDto dto) {
    return ResponseEntity.ok(userService.login(dto));
  }

  @GetMapping("/me")
  public ResponseEntity<?> me(@AuthenticationPrincipal AuthedUser user) {
    if (user == null) return ResponseEntity.status(401).build();
    return ResponseEntity.ok(user);
  }
}