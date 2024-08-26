package com.batman.service.impl;

import java.util.List;
import java.util.Set;

import org.springframework.context.ApplicationEventPublisher;
//import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import com.batman.dto.discount.DiscountRequest;
import com.batman.entity.Discount;
import com.batman.events.DiscountCreatedEvent;
import com.batman.mapper.CommonMapper;
import com.batman.repository.IDiscountRepository;
import com.batman.service.IDiscountService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class DiscountServiceImpl implements IDiscountService {

	private final IDiscountRepository discountRepository;

	private final CommonMapper mapper;
	
    private final ApplicationEventPublisher applicationEventPublisher;

	@Override
	public Discount createDiscount(DiscountRequest discountRequest, BindingResult bindingResult) {
		
		List<Discount> list = discountRepository.findDiscountsOfGames(discountRequest.getGameIds());
		if (!list.isEmpty()) {
			throw new RuntimeException(
					"Already A Discount Exists For one of this Ids ::" + discountRequest.getGameIds());
		}
		Discount discount = mapper.convertToEntity(discountRequest, Discount.class);
		discount.setIsExpired(false);
		Discount savedDiscount = discountRepository.save(discount);
		log.info("Discount Added with ID :: {} ...",savedDiscount.getId());
        log.info("Publishing Discount Created Event ... ");
        DiscountCreatedEvent discountCreatedEvent = new DiscountCreatedEvent(this, savedDiscount);
        applicationEventPublisher.publishEvent(discountCreatedEvent);
        log.info("Leaving Create Discount ...");
        return savedDiscount;
	}

	@Override
	public List<Discount> getDiscountByGameIds(Set<Integer> gameIds) {
		log.info("Discount Service Fetching Game Discounts For :::" + gameIds);
		return discountRepository.findDiscountsOfGames(gameIds);

	}

	@Override
	public Discount getDiscountById(Integer discountId) {
		return discountRepository.findById(discountId).orElse(null);
	}

}
