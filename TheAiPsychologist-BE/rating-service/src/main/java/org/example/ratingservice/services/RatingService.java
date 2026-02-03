package org.example.ratingservice.services;

import lombok.AllArgsConstructor;
import org.example.ratingservice.entities.Rating;
import org.example.ratingservice.repositories.RatingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class RatingService {
    private RatingRepository ratingRepository;

    public List<Rating> findByTestId(Integer testId) {
        return ratingRepository.findByTestId(testId).orElseThrow(()->new RuntimeException("testId not found"));
    }

    public Rating createRating(Rating rating) {
        return ratingRepository.save(rating);
    }

    public List<Rating> findAll(){
        return ratingRepository.findAll();
    }

    public void deleteByID(Integer Id) {
        ratingRepository.deleteById(Id);
    }
}
