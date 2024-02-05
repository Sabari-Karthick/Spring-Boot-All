package com.Batman.service;

import java.time.LocalTime;

import org.springframework.stereotype.Service;

@Service
public class WishServiceImpl implements IWishService {

	@Override
	public String generateMessage() {
		
		
		 LocalTime time = LocalTime.now();
		 int hour = time.getHour();
		 String msg;
		 if(hour<12) {
			 msg="Kalai Vanakam da Pallupudungi";
		 }else {
			 msg="Kundu Thailee Thoonguda";
		 }
		return msg;
	}

}
