package com.fortress.BookingHub.controller;

import com.fortress.BookingHub.dto.chat.ChatInboxDTO;
import com.fortress.BookingHub.dto.chat.ChatMessage;
import com.fortress.BookingHub.entity.Message;
import com.fortress.BookingHub.entity.MyUserDetails;
import com.fortress.BookingHub.entity.User;
import com.fortress.BookingHub.repository.MessageRepository;
import com.fortress.BookingHub.repository.UserRepository;
import com.fortress.BookingHub.service.chat.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private MessageRepository messageRepository;


    @Autowired
    private ChatService chatService;

    @MessageMapping("/chat.send")
    public void sendMessage(@Payload ChatMessage chatMessage) {
        User sender = userRepository.findById(chatMessage.getSenderId()).orElseThrow();
        User receiver = userRepository.findById(chatMessage.getReceiverId()).orElseThrow();

        // sacuvaj poruku
        Message message = new Message();
        message.setSender(sender);
        message.setReceiver(receiver);
        message.setContent(chatMessage.getContent());
        message.setApartmentUnitId(chatMessage.getApartmentUnitId());
        message.setTimestamp(LocalDateTime.now());
        messageRepository.save(message);

        // posalji poruku primaocu
        messagingTemplate.convertAndSend(
                "/topic/messages/" + receiver.getId(),
                chatMessage
        );
    }


    @GetMapping("/{userId}/{receiverId}/{apartmentUnitId}/messages")
    public List<ChatMessage> getChatHistory(
            @PathVariable Long userId,
            @PathVariable Long receiverId,
            @PathVariable UUID apartmentUnitId
    ) {
        return chatService.getMessagesBetween(userId, receiverId, apartmentUnitId);
    }


    @GetMapping("/inbox")
    public List<ChatInboxDTO> getInbox(@AuthenticationPrincipal MyUserDetails userDetails) {
        Long userId = userDetails.getUser().getId();
        return chatService.getInbox(userId);
    }

}
