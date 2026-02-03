package org.example.testservice.services;

import org.example.testservice.Repositories.TestRepository;
import org.example.testservice.entities.Question;
import org.example.testservice.entities.Test;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class TestService {
    TestRepository testRepository;


    public Test saveTest(Test test) {
        return testRepository.save(test);
    }
    public Test addQuestion(Integer testId , String question){
        Test test = testRepository.findById(testId)
                .orElseThrow(() -> new EntityNotFoundException("Test Not Found"));
        Question question1 = new Question();
        question1.setQuestion(question);
        question1.setTest(test);
        test.getQuestions().add(question1);
        testRepository.save(test);
        return test;

    }

    public List<Test> getAllTests() {
        return testRepository.findAll();
    }

    public Test updateTest(Integer testID , Test test) {
        Test oldtest = testRepository.findById(testID)
                .orElseThrow(() -> new EntityNotFoundException("Test Not Found"));
        if(test.getDescription()!=null){
            oldtest.setDescription(test.getDescription());
        }
        if(test.getName()!=null){
            oldtest.setName(test.getName());
        }
        testRepository.save(oldtest);
        return oldtest;
    }

    public Test getTestById(Integer testId) {
        Test test =  testRepository.findById(testId)
                .orElseThrow(() -> new EntityNotFoundException("Test Not Found"));
        return test;
    }

    public void deleteTest(Integer testId) {
        if(testRepository.existsById(testId)){
            testRepository.deleteById(testId);
        }
        else {
            throw new EntityNotFoundException("Test Not Found");
        }
    }

    public Test findByName(String name) {
        return testRepository.findByName(name)
                .orElseThrow(() ->new EntityNotFoundException("Test Not Found"));
    }

    public List<Question> getQuestionsByTest(Integer testId) {
        Test test =  testRepository.findById(testId)
                .orElseThrow(() -> new EntityNotFoundException("Test Not Found"));
        return test.getQuestions();
    }

    public List<Test> getTestsByCategorie(String categorie) {
        return testRepository.findByCategory(categorie);

    }
}
