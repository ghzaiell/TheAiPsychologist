package org.example.testservice.feignLogic;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "rating-service")
public interface RatingRestClient {
@GetMapping("/rating/byUserId/{testId}")
List<RatingData> findRatingByUsedId(@PathVariable Integer testId);
}
