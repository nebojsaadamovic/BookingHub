package com.fortress.BookingHub.dto.chat;
import java.util.UUID;
import java.time.LocalDateTime;

import java.time.LocalDateTime;
import java.util.UUID;

public class ChatInboxDTO {

    private UUID apartmentUnitId;
    private String apartmentName;
    private Long apartmentOwnerId;
    private Long otherUserId;
    private String otherUserFirstName;
    private String otherUserLastName;
    private Long totalMessages;
    private LocalDateTime lastMessageTime;
    private String lastMessage;
    private Long lastSenderId;

    // NOVO: putanja glavne slike apartmana
    private String apartmentMainImage;

    // Default constructor
    public ChatInboxDTO() {}

    // Konstruktor sa novim poljem
    public ChatInboxDTO(UUID apartmentUnitId, String apartmentName, Long apartmentOwnerId, Long otherUserId, String otherUserFirstName, String otherUserLastName, Long totalMessages, LocalDateTime lastMessageTime, String lastMessage, Long lastSenderId, String apartmentMainImage) {
        this.apartmentUnitId = apartmentUnitId;
        this.apartmentName = apartmentName;
        this.apartmentOwnerId = apartmentOwnerId;
        this.otherUserId = otherUserId;
        this.otherUserFirstName = otherUserFirstName;
        this.otherUserLastName = otherUserLastName;
        this.totalMessages = totalMessages;
        this.lastMessageTime = lastMessageTime;
        this.lastMessage = lastMessage;
        this.lastSenderId = lastSenderId;
        this.apartmentMainImage = apartmentMainImage;
    }

    // Getters i Setters
    public UUID getApartmentUnitId() { return apartmentUnitId; }
    public void setApartmentUnitId(UUID apartmentUnitId) { this.apartmentUnitId = apartmentUnitId; }

    public String getApartmentName() { return apartmentName; }
    public void setApartmentName(String apartmentName) { this.apartmentName = apartmentName; }

    public Long getApartmentOwnerId() { return apartmentOwnerId; }
    public void setApartmentOwnerId(Long apartmentOwnerId) { this.apartmentOwnerId = apartmentOwnerId; }

    public Long getOtherUserId() { return otherUserId; }
    public void setOtherUserId(Long otherUserId) { this.otherUserId = otherUserId; }

    public String getOtherUserFirstName() { return otherUserFirstName; }
    public void setOtherUserFirstName(String otherUserFirstName) { this.otherUserFirstName = otherUserFirstName; }

    public String getOtherUserLastName() { return otherUserLastName; }
    public void setOtherUserLastName(String otherUserLastName) { this.otherUserLastName = otherUserLastName; }

    public Long getTotalMessages() { return totalMessages; }
    public void setTotalMessages(Long totalMessages) { this.totalMessages = totalMessages; }

    public LocalDateTime getLastMessageTime() { return lastMessageTime; }
    public void setLastMessageTime(LocalDateTime lastMessageTime) { this.lastMessageTime = lastMessageTime; }

    public String getLastMessage() { return lastMessage; }
    public void setLastMessage(String lastMessage) { this.lastMessage = lastMessage; }

    public Long getLastSenderId() { return lastSenderId; }
    public void setLastSenderId(Long lastSenderId) { this.lastSenderId = lastSenderId; }

    public String getApartmentMainImage() { return apartmentMainImage; }
    public void setApartmentMainImage(String apartmentMainImage) { this.apartmentMainImage = apartmentMainImage; }
}