package security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import repository.UserRepository;

public class JpaUserDetailsService implements UserDetailsService{
	 private final UserRepository userRepository;

	  public JpaUserDetailsService(UserRepository userRepository) { this.userRepository = userRepository; }

	  @Override
	  public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
	    var user = userRepository.findByEmail(email)
	        .orElseThrow(() -> new UsernameNotFoundException("Utente non trovato"));
	    return org.springframework.security.core.userdetails.User
	        .withUsername(user.getEmail())
	        .password(user.getPassword())
	        .authorities(List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name())))
	        .accountExpired(false).accountLocked(false).credentialsExpired(false).disabled(false)
	        .build();
	  }
}
