package org.example.ratingservice.controllers;

import lombok.AllArgsConstructor;
import org.example.ratingservice.entities.Rating;
import org.example.ratingservice.repositories.RatingRepository;
import org.example.ratingservice.services.RatingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@AllArgsConstructor
@RestController
@RequestMapping("rating")
public class RatingController {
    private RatingService ratingService;

    @GetMapping("/all")
    public List<Rating> findAll() {
        return ratingService.findAll();
    }


    @GetMapping("/byUserId/{testId}")
    public List<Rating> findByTestId(@PathVariable Integer testId) {
        return ratingService.findByTestId(testId);
    }

    @PostMapping
    public Rating createRating(@RequestBody Rating rating) {
        return ratingService.createRating(rating);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id) {
        ratingService.deleteByID(id);

    }

}
