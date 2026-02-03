package org.example.testservice.controllers;

import lombok.AllArgsConstructor;
import org.example.testservice.entities.Question;
import org.example.testservice.entities.Test;
import org.example.testservice.services.TestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RequestMapping("testapi/test")
@RestController
public class TestController {

    private final TestService testService;

    // Create a test with questions
    @PostMapping
    public ResponseEntity<Test> createTest(@RequestBody Test test) {
        // Set useNumber to 0 if not already set
        if (test.getUseNumber() == null) {
            test.setUseNumber(0);
        }

        // Make sure each question points back to the parent test
        if (test.getQuestions() != null) {
            for (Question q : test.getQuestions()) {
                q.setTest(test);
            }
        }

        Test savedTest = testService.saveTest(test); // or testRepository.save(test) if direct
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTest);
    }
    // Add a question to a test
    @PostMapping("/{testId}/questions")
    public ResponseEntity<Test> addQuestion(
            @PathVariable Integer testId,
            @RequestParam String question) {

        Test test = testService.addQuestion(testId, question);
        return ResponseEntity.ok(test);
    }

    // Get all tests
    @GetMapping
    public ResponseEntity<List<Test>> getAllTests() {
        return ResponseEntity.ok(testService.getAllTests());
    }

    // Get test by ID
    @GetMapping("/{id}")
    public ResponseEntity<Test> getTestById(@PathVariable Integer id) {
        return ResponseEntity.ok(testService.getTestById(id));
    }

    // Get test by name
    @GetMapping("/by-name/{name}")
    public ResponseEntity<Test> getTestByName(@PathVariable String name) {
        return ResponseEntity.ok(testService.findByName(name));
    }

    // Update test
    @PutMapping("/{id}")
    public ResponseEntity<Test> updateTest(
            @PathVariable Integer id,
            @RequestBody Test test) {

        return ResponseEntity.ok(testService.updateTest(id, test));
    }

    // Delete test
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTest(@PathVariable Integer id) {
        testService.deleteTest(id);
        return ResponseEntity.noContent().build();
    }

    // Get questions by test
    @GetMapping("/{id}/questions")
    public ResponseEntity<List<Question>> getQuestionsByTest(@PathVariable Integer id) {
        return ResponseEntity.ok(testService.getQuestionsByTest(id));
    }
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Test>> getTestByCategory(@PathVariable String category) {
        return ResponseEntity.ok(testService.getTestsByCategorie(category));
    }
}

