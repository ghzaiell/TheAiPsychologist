package org.example.testservice.controllers;

import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.AllArgsConstructor;
import org.example.testservice.entities.Question;
import org.example.testservice.entities.Test;
import org.example.testservice.entities.TestTermine;
import org.example.testservice.services.TestService;
import org.example.testservice.services.TestTermineService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@AllArgsConstructor
@RequestMapping("testtermineapi/test-termine")
@RestController
public class TestTermineController {
    private final TestTermineService testTermineService;


    // ✅ Create finished test
    @PostMapping("/{testID}/{userId}")
    public ResponseEntity<TestTermine> createTestTermine(
            @PathVariable Integer testID,
            @PathVariable Integer userId
           ) {
      TestTermine test = testTermineService.createTestTermine(testID, userId);

        return ResponseEntity.status(HttpStatus.CREATED).body(test);
    }

    // ✅ Get all finished tests
    @GetMapping
    public ResponseEntity<List<TestTermine>> getAllTestTermines() {
        return ResponseEntity.ok(testTermineService.findAllTestTermines());
    }

    // ✅ Get finished test by ID
    @GetMapping("/{id}")
    public ResponseEntity<TestTermine> getTestTermineById(@PathVariable Integer id) {
        return ResponseEntity.ok(testTermineService.findTestTermineByID(id));
    }

    // ✅ UPDATED: Get finished tests by user ID (LIST)
    @GetMapping("/by-user/{userId}")
    public ResponseEntity<List<TestTermine>> getTestTerminesByUserId(
            @PathVariable Integer userId) {

        return ResponseEntity.ok(
                testTermineService.findTestTermineByUserId(userId)
        );
    }

    // ✅ Update finished test
    @PutMapping("/{id}")
    public ResponseEntity<TestTermine> updateTestTermine(
            @PathVariable Integer id,
            @RequestBody TestTermine updatedTest) {

        return ResponseEntity.ok(
                testTermineService.updateTestTermine(updatedTest, id)
        );
    }

    // ✅ Delete finished test
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTestTermine(@PathVariable Integer id) {
        testTermineService.deleteTestTermine(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{id}/analyse")
    public ResponseEntity<Map<String, String>> analyseTest(@PathVariable Integer id) {
        try {
            Map<String, String> result = testTermineService.analysePsychTest(id);
            return ResponseEntity.ok(result); // returns { "result": "..." }
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", e.getMessage()));
        }
    }

}
