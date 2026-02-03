package org.example.testservice.controllers;

import lombok.AllArgsConstructor;
import org.example.testservice.feignLogic.RatingData;
import org.example.testservice.feignLogic.RatingRestClient;
import org.example.testservice.services.TestService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RequestMapping("/ratings")
@RestController
@AllArgsConstructor
public class RatingController {
    private TestService testService;
    private RatingRestClient ratingRestClient;

@GetMapping("/{userId}")
    public List<RatingData> findRatingByUserId(@PathVariable Integer userId) {

    return ratingRestClient.findRatingByUsedId(userId);
}

}
