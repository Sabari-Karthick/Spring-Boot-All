package com.batman.runners;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.batman.service.TokenProviderService;

import lombok.extern.slf4j.Slf4j;


@Component
@Slf4j
public class AppRunner implements ApplicationRunner{
	

	@Override
	public void run(ApplicationArguments args) throws Exception {
		
		log.info("Entering Run ...");
		
		String token = TokenProviderService.createToken();
		
		log.info("Token Created ...");
		
		TokenProviderService.parseToken(token);
		
	}

}
