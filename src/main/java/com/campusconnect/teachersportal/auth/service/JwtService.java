    package com.campusconnect.teachersportal.auth.service;

    import com.campusconnect.teachersportal.common.enums.Role;
    import io.jsonwebtoken.Claims;
    import io.jsonwebtoken.Jwts;
    import io.jsonwebtoken.SignatureAlgorithm;
    import io.jsonwebtoken.security.Keys;
    import org.springframework.beans.factory.annotation.Value;
    import org.springframework.stereotype.Service;

    import javax.crypto.SecretKey;
    import java.util.Date;
    import java.util.HashMap;
    import java.util.Map;

    @Service
    public class JwtService {
        
        @Value("${teachers-portal.jwt.secret}")
        private String secret;
        
        @Value("${teachers-portal.jwt.expiration}")
        private Long expiration;
        
        private SecretKey getSigningKey() {
            return Keys.hmacShaKeyFor(secret.getBytes());
        }
        
        public String generateToken(String docenteId, Role role) {
            Map<String, Object> claims = new HashMap<>();
            claims.put("role", role.name());
            return createToken(claims, docenteId);
        }
        
        private String createToken(Map<String, Object> claims, String subject) {
            return Jwts.builder()
                    .setClaims(claims)
                    .setSubject(subject)
                    .setIssuedAt(new Date(System.currentTimeMillis()))
                    .setExpiration(new Date(System.currentTimeMillis() + expiration))
                    .signWith(getSigningKey(), SignatureAlgorithm.HS512)
                    .compact();
        }
        
        public String extractDocenteId(String token) {
            return extractClaim(token, Claims::getSubject);
        }
        
        public Role extractRole(String token) {
            String roleStr = extractClaim(token, claims -> claims.get("role", String.class));
            return Role.valueOf(roleStr);
        }
        
        public Date extractExpiration(String token) {
            return extractClaim(token, Claims::getExpiration);
        }
        
        public <T> T extractClaim(String token, java.util.function.Function<Claims, T> claimsResolver) {
            final Claims claims = extractAllClaims(token);
            return claimsResolver.apply(claims);
        }
        
        private Claims extractAllClaims(String token) {
            return Jwts.parser()
                    .setSigningKey(getSigningKey())
                    .parseClaimsJws(token)
                    .getBody();
        }
        
        public Boolean isTokenExpired(String token) {
            return extractExpiration(token).before(new Date());
        }
        
        public Boolean validateToken(String token, String docenteId) {
            final String extractedDocenteId = extractDocenteId(token);
            return (extractedDocenteId.equals(docenteId) && !isTokenExpired(token));
        }
    }
