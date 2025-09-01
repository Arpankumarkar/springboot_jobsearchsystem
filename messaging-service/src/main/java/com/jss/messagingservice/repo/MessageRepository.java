package com.jss.messagingservice.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jss.messagingservice.model.Message;

public interface MessageRepository extends JpaRepository<Message, Long>{

	List<Message> findByReceiverId(Long receiverId);
	List<Message> findBySenderId(Long senderId);
}
