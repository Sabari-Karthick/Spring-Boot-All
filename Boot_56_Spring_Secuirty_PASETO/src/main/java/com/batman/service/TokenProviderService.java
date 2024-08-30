package com.batman.service;

import java.security.KeyPair;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Random;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import dev.paseto.jpaseto.Paseto;
import dev.paseto.jpaseto.PasetoParser;
import dev.paseto.jpaseto.Pasetos;
import dev.paseto.jpaseto.Version;
import dev.paseto.jpaseto.lang.Keys;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class TokenProviderService {
	
	
    private static final SecretKey SHARED_SECRET = Keys.secretKey();
    private static final KeyPair KEY_PAIR = Keys.keyPairFor(Version.V1);
    
    
    public static String createToken() {
    	log.info("Entering Create Token...");
        Instant now = Instant.now();

        String token = Pasetos.V1.LOCAL.builder()
                .setSharedSecret(SHARED_SECRET)
                .setIssuedAt(now)
                .setExpiration(now.plus(1, ChronoUnit.HOURS))//	Set the exp claim to one hour in the future
                .setAudience("gamers")
                .setIssuer("steam")
                .claim("1d20", new Random().nextInt(20) + 1)//Custom Claim
                .compact();//	Serialize the token into a string

        log.info("Leaving Create Token...");
        return token;
    }
   
    
    // NOTE :: JPaseto validates the "expiration" and "not before" attributes (or "claims") automatically for you
    public static Paseto parseToken(String token) {
    	log.info("Entering Parse Token ...");
        PasetoParser parser = Pasetos.parserBuilder()
                .setSharedSecret(SHARED_SECRET) //Use the same SHARED_SECRET that was used to create the token
                .setPublicKey(KEY_PAIR.getPublic())
                .build();

        Paseto result = parser.parse(token);
        
        log.info("Token :: {}",result);
        
        String audience = result.getClaims().getAudience();
        
        log.info("Audience :: {}",audience);
        
        int rolledValue = result.getClaims().get("1d20", Integer.class); 
        log.info("1d20 rolled {} ",rolledValue);
        
        
        log.info("Leaving Parse Token ...");
        return result;
    }
    
    public static Paseto parseTokenWithRequirements(String token) {
        PasetoParser parser = Pasetos.parserBuilder()
                .setSharedSecret(SHARED_SECRET)
                .setPublicKey(KEY_PAIR.getPublic())
                .requireAudience("gamers")
                .requireIssuer("steam")
                .build();

        Paseto result = parser.parse(token);
        
        log.info("Token :: {}",result);
        
        String audience = result.getClaims().getAudience();
        
        log.info("Audience :: {}",audience);
        
        int rolledValue = result.getClaims().get("1d20", Integer.class); 
        log.info("1d20 rolled {} ",rolledValue);
        
        return result;
    }

}
