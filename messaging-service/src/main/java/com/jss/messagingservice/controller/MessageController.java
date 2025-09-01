package com.jss.messagingservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jss.messagingservice.model.Message;
import com.jss.messagingservice.repo.MessageRepository;

@RestController
@RequestMapping("/messages")
public class MessageController {
	
	@Autowired
	private MessageRepository repo;
	
	@PostMapping
    public Message send(@RequestBody Message m) {
	
    return repo.save(m);
    }
    
	@GetMapping("/reveived")
	public List<Message> received(@RequestParam Long receiverId){
		return repo.findByReceiverId(receiverId);
		
	}
	
	@GetMapping("/sent")
	public List<Message> sent(@RequestParam Long senderId){
		
		return repo.findBySenderId(senderId);
		
	}
	
}
