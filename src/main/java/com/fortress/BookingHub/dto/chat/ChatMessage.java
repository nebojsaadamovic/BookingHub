package com.fortress.BookingHub.dto.chat;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;


@Data
//@NoArgsConstructor
//@AllArgsConstructor
public class ChatMessage {
    private Long senderId;
    private Long receiverId;
    private String content;
    private LocalDateTime timestamp;
    private UUID apartmentUnitId;


    public Long getSenderId() {
        return senderId;
    }

    public void setSenderId(Long senderId) {
        this.senderId = senderId;
    }

    public Long getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(Long receiverId) {
        this.receiverId = receiverId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public UUID getApartmentUnitId() {
        return apartmentUnitId;
    }

    public void setApartmentUnitId(UUID apartmentUnitId) {
        this.apartmentUnitId = apartmentUnitId;
    }

    public ChatMessage() {
    }

    public ChatMessage(Long senderId, Long receiverId, String content, LocalDateTime timestamp, UUID apartmentUnitId) {
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.content = content;
        this.timestamp = timestamp;
        this.apartmentUnitId = apartmentUnitId;
    }
}
