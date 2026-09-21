package com.fortress.BookingHub.repository;

import com.fortress.BookingHub.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByReceiverId(Long receiverId);

    // Pravi query za čitanje chat istorije po dva korisnika
//    List<Message> findBySender_IdAndReceiver_IdOrReceiver_IdAndSender_IdAndApartmentUnitIdOrderByTimestampAsc(
//            Long senderId1, Long receiverId1, UUID apartmentId1,
//            Long senderId2, Long receiverId2, UUID apartmentId2
//    );

    @Query("""
                SELECT m
                FROM Message m
                WHERE
                    ((m.sender.id = :user1 AND m.receiver.id = :user2)
                    OR (m.sender.id = :user2 AND m.receiver.id = :user1))
                    AND m.apartmentUnitId = :apartmentUnitId
                ORDER BY m.timestamp ASC
            """)
    List<Message> findChatHistory(
            @Param("user1") Long user1,
            @Param("user2") Long user2,
            @Param("apartmentUnitId") UUID apartmentUnitId
    );


    @Query(value = """
SELECT
    m.apartment_unit_id,
    a.name AS apartment_name,
    a.user_id AS apartment_owner_id,

    ai.file_path AS apartment_main_image,

    CASE
        WHEN m.sender_id = :userId THEN m.receiver_id
        ELSE m.sender_id
    END AS other_user_id,

    u.first_name AS other_user_first_name,
    u.last_name AS other_user_last_name,

    totals.total_messages,
    last_msg.timestamp AS last_message_time,
    last_msg.content AS last_message,
    last_msg.sender_id AS last_sender_id

FROM messages m

LEFT JOIN apartment_unit a
       ON m.apartment_unit_id = a.id

LEFT JOIN apartment_image ai
       ON ai.apartment_unit_id = m.apartment_unit_id
      AND ai.main_img = true

LEFT JOIN user u
       ON u.id = (
            CASE
                WHEN m.sender_id = :userId THEN m.receiver_id
                ELSE m.sender_id
            END
        )

LEFT JOIN (
    SELECT
        CASE
            WHEN sender_id = :userId THEN receiver_id
            ELSE sender_id
        END AS other_user_id,
        apartment_unit_id,
        COUNT(*) AS total_messages
    FROM messages
    WHERE sender_id = :userId OR receiver_id = :userId
    GROUP BY apartment_unit_id, other_user_id
) totals
       ON totals.apartment_unit_id = m.apartment_unit_id
      AND totals.other_user_id = CASE
            WHEN m.sender_id = :userId THEN m.receiver_id
            ELSE m.sender_id
        END

LEFT JOIN (
    SELECT t1.apartment_unit_id, t1.sender_id, t1.receiver_id, t1.content, t1.timestamp
    FROM messages t1
    INNER JOIN (
        SELECT
            apartment_unit_id,
            CASE
                WHEN sender_id = :userId THEN receiver_id
                ELSE sender_id
            END AS other_user_id,
            MAX(timestamp) AS max_time
        FROM messages
        WHERE sender_id = :userId OR receiver_id = :userId
        GROUP BY apartment_unit_id, other_user_id
    ) t2
      ON t1.apartment_unit_id = t2.apartment_unit_id
     AND ((t1.sender_id = :userId AND t1.receiver_id = t2.other_user_id)
       OR (t1.receiver_id = :userId AND t1.sender_id = t2.other_user_id))
     AND t1.timestamp = t2.max_time
) last_msg
       ON last_msg.apartment_unit_id = m.apartment_unit_id
      AND ((last_msg.sender_id = :userId AND last_msg.receiver_id = CASE
            WHEN m.sender_id = :userId THEN m.receiver_id
            ELSE m.sender_id
        END)
       OR (last_msg.receiver_id = :userId AND last_msg.sender_id = CASE
            WHEN m.sender_id = :userId THEN m.receiver_id
            ELSE m.sender_id
        END))

WHERE m.sender_id = :userId OR m.receiver_id = :userId

GROUP BY
    m.apartment_unit_id,
    other_user_id,
    ai.file_path

ORDER BY last_msg.timestamp DESC
        """, nativeQuery = true)
    List<Object[]> getChatInbox(@Param("userId") Long userId);
}
