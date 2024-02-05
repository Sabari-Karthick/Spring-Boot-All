package com.Batman.service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Service
public class JWT_Util {

	@Value("${secret-key}")
	private String SECRET_KEY;

	public String extractUsername(String token) {
		return extractClaim(token, Claims::getSubject);
	}

	public Date extractExpiration(String token) {
		return extractClaim(token, Claims::getExpiration);
	}

	public <T> T extractClaim (String token, Function<Claims, T> claimsResolver) {//to figure what the claims are?
		final Claims claims = extractAllClaims (token); 
		return claimsResolver.apply(claims);
	}

	private Claims extractAllClaims (String token) { 
		return Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody();
	}

	private Boolean isTokenExpired(String token) {
		return extractExpiration(token).before(new Date());
	}

	public String generateToken(UserDetails userDetails) {//accepts the user details returned by the userdetails service
		Map<String, Object> claims = new HashMap<>();//pay-load can be added
		return createToken(claims, userDetails.getUsername());
	}

	private String createToken(Map<String, Object> claims, String subject) {
		return Jwts
			  .builder()//uses builder pattern
			  .setClaims(claims)//attach the claims
			  .setSubject(subject)//the person who to which the authentication happened
			  .setIssuedAt(new Date(System.currentTimeMillis()))//issued date
			  .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))//Expire date
			  .signWith(SignatureAlgorithm.HS256, SECRET_KEY)//sign with the secret key of the application
			  .compact(); //end of builder pattern
	}

	public Boolean validateToken(String token, UserDetails userDetails) {
		final String username = extractUsername(token);
		return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
	}

}
