package org.example.ratingservice.repositories;

import org.example.ratingservice.entities.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface RatingRepository extends JpaRepository<Rating, Integer> {
    Optional<List<Rating>> findByTestId(Integer testId);
}
