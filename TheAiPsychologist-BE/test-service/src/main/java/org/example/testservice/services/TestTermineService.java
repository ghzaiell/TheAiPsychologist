package org.example.testservice.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.testservice.Repositories.TestRepository;
import org.example.testservice.Repositories.TestTermineRepository;
import org.example.testservice.entities.Question;
import org.example.testservice.entities.Test;
import org.example.testservice.entities.TestTermine;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
@Transactional
public class TestTermineService {
    TestTermineRepository testTermineRepository;
    TestRepository  testRepository;
    ChatClient chatClient;

    public TestTermine createTestTermine(Integer testID , Integer userID  ){
        TestTermine testTermine = new TestTermine();
        Test test = testRepository.findById(testID)
                .orElseThrow(() -> new RuntimeException("Test not found"));
        test.setUseNumber(test.getUseNumber() + 1) ;
        testRepository.save(test);

        testTermine.setAnswers(new ArrayList<>(test.getQuestions())); // copy questions
        testTermine.setTestName(test.getName());
        testTermine.setUserId(userID);
        testTermine.setCategorie(test.getCategory());

        return testTermineRepository.save(testTermine);

    }

    public List<TestTermine> findAllTestTermines() {
        return testTermineRepository.findAll();
    }

    public List<TestTermine> findTestTermineByUserId(Integer userId) {
        return testTermineRepository.findAll()
                .stream()
                .filter(test -> test.getUserId().equals(userId)).collect(Collectors.toList());
    }

    public TestTermine findTestTermineByID(Integer id) {
        return testTermineRepository.findById(id).get();
    }

    public TestTermine updateTestTermine(TestTermine updatedtest,Integer id) {
        TestTermine test = testTermineRepository.findById(id).get();

        test.setAnswers(updatedtest.getAnswers());
        test.setResult(updatedtest.getResult());
        testTermineRepository.save(test);
        return test;
    }

    public void deleteTestTermine(Integer id) {
        TestTermine test = testTermineRepository.findById(id).get();
        testTermineRepository.delete(test);
    }
    // a complete

    public Map<String, String> analysePsychTest(Integer testTermineId) {
        // 1️⃣ Fetch TestTermine
        TestTermine test = testTermineRepository.findById(testTermineId)
                .orElseThrow(() -> new RuntimeException("TestTermine not found"));

        // 2️⃣ Prepare AI prompt
        String testData = test.toString(); // includes testName and answers
        String prompt = """
                You are a professional psychologist assistant.
                Your task is to analyze the psychological test answers provided below
                and give result based on data and test name as psychologist  .
                Output ONLY a concise summary in JSON format.
                
                OUTPUT FORMAT (EXACT):
                {
                  "result": "short and clear analysis of this test"
                }
                
                TEST DATA:
                %s
                """.formatted(testData);

        // 3️⃣ Call the AI/chatbot
        String response = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        // 4️⃣ Clean AI response
        String cleanedResponse = response
                .replaceAll("(?s)```json", "")
                .replaceAll("(?s)```", "")
                .trim();
        System.out.println("----------");
        System.out.println(cleanedResponse);
        System.out.println("----------");
        ObjectMapper mapper = new ObjectMapper();
        try {
            // 5️⃣ Parse JSON response
            Map<String, String> jsonResult = mapper.readValue(cleanedResponse, new TypeReference<>() {});

            // 6️⃣ Update TestTermine result field
            test.setResult(jsonResult.getOrDefault("result", "no result"));
            testTermineRepository.save(test);

            // 7️⃣ Return JSON
            return jsonResult;

        } catch (Exception e) {
            throw new RuntimeException("Invalid AI JSON response: " + response, e);
        } }
}

