package com.fortress.BookingHub.service.chat;

import com.fortress.BookingHub.dto.chat.ChatInboxDTO;
import com.fortress.BookingHub.dto.chat.ChatMessage;
import com.fortress.BookingHub.entity.Message;
import com.fortress.BookingHub.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.nio.ByteBuffer;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ChatService {

    private final MessageRepository messageRepository;

    public ChatService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

//    public List<ChatMessage> getMessagesBetween(Long userId, Long receiverId, UUID apartmentUnitId) {
//        List<Message> messages = messageRepository
//                .findBySender_IdAndReceiver_IdOrReceiver_IdAndSender_IdAndApartmentUnitIdOrderByTimestampAsc(
//                        userId, receiverId,apartmentUnitId,
//                        userId, receiverId,apartmentUnitId
//                );
//
//        return messages.stream()
//                .map(m -> new ChatMessage(
//                        m.getSender().getId(),
//                        m.getReceiver().getId(),
//                        m.getContent(),
//                        m.getTimestamp(),
//                        m.getApartmentUnitId()
//                ))
//                .collect(Collectors.toList());
//    }

    public List<ChatMessage> getMessagesBetween(Long userId, Long receiverId, UUID apartmentUnitId) {
        List<Message> messages = messageRepository.findChatHistory(userId, receiverId, apartmentUnitId);

        return messages.stream()
                .map(m -> new ChatMessage(
                        m.getSender().getId(),
                        m.getReceiver().getId(),
                        m.getContent(),
                        m.getTimestamp(),
                        m.getApartmentUnitId()
                ))
                .collect(Collectors.toList());
    }

    public List<ChatInboxDTO> getInbox(Long userId) {
        List<Object[]> rows = messageRepository.getChatInbox(userId);

        return rows.stream().map(r -> {
            // UUID apartmana
            UUID apartmentUnitId = null;
            if (r[0] != null) {
                if (r[0] instanceof byte[]) {
                    ByteBuffer bb = ByteBuffer.wrap((byte[]) r[0]);
                    apartmentUnitId = new UUID(bb.getLong(), bb.getLong());
                } else {
                    apartmentUnitId = UUID.fromString(r[0].toString());
                }
            }

            return new ChatInboxDTO(
                    apartmentUnitId,                 //0
                    r[1] != null ? r[1].toString() : null, //1
                    toLong(r[2]),                    //2 apartment_owner_id
                    toLong(r[4]),                    //3 other_user_id
                    r[5] != null ? r[5].toString() : null, //4 first_name
                    r[6] != null ? r[6].toString() : null, //5 last_name
                    toLong(r[7]),                    //6 total_messages
                    toLocalDateTime(r[8]),           //7 last_message_time
                    r[9] != null ? r[9].toString() : null, //8 last_message
                    toLong(r[10]),                   //9 last_sender_id
                    r[3] != null ? r[3].toString() : null  //10 apartment_main_image
            );
        }).toList();
    }

    // helper za sigurno parsiranje Long
    private Long toLong(Object o) {
        if (o == null) return null;
        if (o instanceof Number) return ((Number) o).longValue();
        try {
            return Long.parseLong(o.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }


    private LocalDateTime toLocalDateTime(Object o) {
        if (o == null) return null;

        if (o instanceof Timestamp) {
            return ((Timestamp) o).toLocalDateTime();
        }

        if (o instanceof Long) {
            Long l = (Long) o;
            return Instant.ofEpochMilli(l)
                    .atZone(ZoneId.systemDefault())
                    .toLocalDateTime();
        }

        return null;
    }

}
