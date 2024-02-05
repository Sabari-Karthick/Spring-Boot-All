package com.Batman.controller;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import com.Batman.model.Message;
import com.Batman.model.OutputMessage;

@Controller
public class MessageController {
	
	@MessageMapping("/chat")//to configure the added  STOMP endpoint
	//The @MessageMapping annotation ensures that, if a message is sent to the /chat destination, the greeting() method is called.
	@SendTo("/topic/messages")//to the subscribed clients
	public OutputMessage send(Message message) throws Exception {
	    String time = new SimpleDateFormat("HH:mm").format(new Date());
	    return new OutputMessage(message.getFrom(), message.getText(), time);
	}

}
