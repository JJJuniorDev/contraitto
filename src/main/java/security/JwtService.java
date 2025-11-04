package security;

import java.util.Date;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

  @Value("${app.jwt.secret}") private String secret;
  @Value("${app.jwt.expiration}") private long expiration;
  @Value("${app.jwt.issuer}") private String issuer;

  public String generateToken(String subject, Map<String, Object> claims) {
    long now = System.currentTimeMillis();
    return Jwts.builder()
        .setClaims(claims)
        .setSubject(subject)
        .setIssuer(issuer)
        .setIssuedAt(new Date(now))
        .setExpiration(new Date(now + expiration))
        .signWith(Keys.hmacShaKeyFor(secret.getBytes()))
        .compact();
  }

  public Jws<Claims> parse(String token) {
    return Jwts.parserBuilder()
        .setSigningKey(Keys.hmacShaKeyFor(secret.getBytes()))
        .requireIssuer(issuer)
        .build()
        .parseClaimsJws(token);
  }
}