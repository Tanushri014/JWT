package excelr.assignment._0.service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
//method to generate token using username 
	
	
	private final SecretKey key = Keys.hmacShaKeyFor(
		    Decoders.BASE64.decode("404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970")
		);
	
	//generate token 
	public String generateToken(String username, String role) {

	    Map<String, Object> claims = new HashMap<>();

	    claims.put("role", role);
	    claims.put("tokenType", "access");

	    return Jwts.builder()
	            .claims(claims)
	            .subject(username)
	            .issuedAt(new Date())
	            .expiration(new Date(System.currentTimeMillis() + 3600000))
	            .signWith(key)
	            .compact();
	}
	 
	 //refresh token
	 public String generateRefreshToken(String username) {

		    return Jwts.builder()
		            .subject(username)
		            .claim("tokenType", "refresh")
		            .issuedAt(new Date())
		            .expiration(new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000L))
		            .signWith(key)
		            .compact();
		}
	 
	 //validate refreshed token
	 public boolean validateRefreshToken(String token) {

		    try {

		        Claims claims = extractAllClaims(token);

		        return "refresh".equals(claims.get("tokenType", String.class));

		    } catch (JwtException | IllegalArgumentException e) {

		        return false;
		    }
		}
	//method to validate the generated jwt token 
	 public boolean validateToken(String token) {

	        try {

	            Jwts.parser()
	                .verifyWith(key)
	                .build()
	                .parseSignedClaims(token);

	            return true;

	        } catch (JwtException | IllegalArgumentException e) {

	            return false;
	        }
	 }
	 //extract all claims
	 
	 
	 private Claims extractAllClaims(String token) {

		    return Jwts.parser()
		            .verifyWith(key)
		            .build()
		            .parseSignedClaims(token)
		            .getPayload();
		}
	 
	 
//	 What does it do?
//			 - Parses the JWT token.
//			 - Verifies its signature using our secret key.
//			 - Extracts all the claims (information) stored inside the token.
	 
	 
	 //extract specific claim generic method
	 public <T> T extractClaim(String token,Function<Claims,T> claimsResolver)
	 {
		 final Claims claims = extractAllClaims(token);

		    return claimsResolver.apply(claims);
		 
	 }
	 
	 public String extractUsername(String token) {

		    return extractClaim(token, Claims::getSubject);
		}
	 
}
