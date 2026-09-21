package com.fortress.BookingHub.repository;


import com.fortress.BookingHub.dto.chat.ChatMessage;
import com.fortress.BookingHub.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatRepository extends JpaRepository<Message, Long> {




}
