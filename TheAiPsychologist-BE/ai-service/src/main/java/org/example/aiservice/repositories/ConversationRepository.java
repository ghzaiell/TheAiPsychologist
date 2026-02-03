package org.example.aiservice.repositories;

import org.example.aiservice.entities.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ConversationRepository extends JpaRepository<Conversation, Integer> {

    Optional<Conversation> findByUserId(Integer userId);
}
