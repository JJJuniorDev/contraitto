package security;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class JwtAuthFilter extends GenericFilter {

  private final JwtService jwtService;

  public JwtAuthFilter(JwtService jwtService) { this.jwtService = jwtService; }

  @Override
  public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
      throws IOException, ServletException {
    HttpServletRequest request = (HttpServletRequest) req;

    String header = request.getHeader(HttpHeaders.AUTHORIZATION);
    if (header != null && header.startsWith("Bearer ")) {
      String token = header.substring(7);
      try {
        var jws = jwtService.parse(token);
        String email = jws.getBody().getSubject();
        String role = (String) jws.getBody().get("role");
        boolean paid = Boolean.TRUE.equals(jws.getBody().get("paid", Boolean.class));

        Collection<? extends GrantedAuthority> auths =
            List.of(new SimpleGrantedAuthority("ROLE_" + role));

        var auth = new UsernamePasswordAuthenticationToken(
            new AuthedUser(email, paid, role), null, auths);
        SecurityContextHolder.getContext().setAuthentication(auth);
      } catch (Exception ignored) { /* token invalido → resta anonimo */ }
    }
    chain.doFilter(req, res);
  }

  public static record AuthedUser(String email, boolean paid, String role) {}
}