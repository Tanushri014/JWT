package excelr.assignment._0.service;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
//method to generate token using username 
	
	
	private final SecretKey key = Keys.hmacShaKeyFor(
		    Decoders.BASE64.decode("YOUR_BASE64_ENCODED_SECRET_KEY")
		);
	
	
	 public String generateToken(String username) {

	        return Jwts.builder()
	                .subject(username)
	                .issuedAt(new Date())
	                .expiration(new Date(System.currentTimeMillis() + 3600000))
	                .signWith(key)
	                .compact();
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
}
