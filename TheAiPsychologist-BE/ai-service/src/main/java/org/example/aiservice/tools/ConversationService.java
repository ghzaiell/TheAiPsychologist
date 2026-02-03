package org.example.aiservice.tools;

import lombok.AllArgsConstructor;
import org.example.aiservice.FeignLogic.TestDto;
import org.example.aiservice.FeignLogic.TestRestClient;
import org.example.aiservice.entities.Conversation;
import org.example.aiservice.repositories.ConversationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ConversationService {


    private ConversationRepository  conversationRepository;
    private TestRestClient testRestClient;

    public Conversation getConversation(Integer conversationId) {
        return  conversationRepository.findById(conversationId).get();
    }
    public Conversation getConversationByUserId(Integer UserId) {
        return  conversationRepository.findByUserId(UserId).get();
    }

    public List<TestDto> getTestsByCatagory(String catagory) {
        return testRestClient.findByCategory(catagory);
    }

    public Conversation newConversation(String msg) {}
}
