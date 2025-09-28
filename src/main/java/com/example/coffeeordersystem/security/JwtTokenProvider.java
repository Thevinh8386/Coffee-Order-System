package com.example.coffeeordersystem.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenProvider {

  private final Key key;

  @Value("${jwt.expiration}")
  private long jwtExpiration;

  @Value("${jwt.refresh-expiration}")
  private long refreshExpiration;

  public JwtTokenProvider(@Value("${jwt.secret}") String jwtSecret) {
    this.key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
  }

  public String generateAccessToken(String username) {
    return Jwts.builder()
        .setSubject(username)
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
        .signWith(key, SignatureAlgorithm.HS256)
        .compact();
  }

  public String generateRefreshToken(String username) {
    return Jwts.builder()
        .setSubject(username)
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + refreshExpiration))
        .signWith(key, SignatureAlgorithm.HS256)
        .compact();
  }

  public String getUsernameFromToken(String token) {
    return Jwts.parserBuilder()
        .setSigningKey(key)
        .build()
        .parseClaimsJws(token)
        .getBody()
        .getSubject();
  }

  // Validate token
  public boolean validateToken(String token) {
    try {
      Jwts.parserBuilder()
          .setSigningKey(key)
          .build()
          .parseClaimsJws(token);
      return true;
    } catch (ExpiredJwtException ex) {
      System.out.println("Token expired: " + ex.getMessage());
    } catch (UnsupportedJwtException ex) {
      System.out.println("Unsupported JWT: " + ex.getMessage());
    } catch (MalformedJwtException ex) {
      System.out.println("Invalid JWT: " + ex.getMessage());
    } catch (IllegalArgumentException ex) {
      System.out.println("Empty JWT claims: " + ex.getMessage());
    }
    return false;
  }
}
