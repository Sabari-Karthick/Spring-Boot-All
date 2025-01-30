package com.batman;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.batman.AdrRegulation.STATE;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class TestRunner implements CommandLineRunner{
	
	private final AdrService service;

	@Override
	public void run(String... args) throws Exception {
		AdrRegulation adrRegulation = AdrRegulation.builder().unNo("1234").packingGroup("123").state(STATE.LIQUID).build();
		String frameAdrUniqueIdentifier2 = service.frameAdrUniqueIdentifier(adrRegulation, true);
		log.info(frameAdrUniqueIdentifier2);
	}

}
