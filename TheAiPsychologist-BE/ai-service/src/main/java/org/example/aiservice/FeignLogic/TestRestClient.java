package org.example.aiservice.FeignLogic;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "test-service")
public interface TestRestClient {
    @GetMapping("/testapi/test/category/{category}")
    List<TestDto>  findByCategory(@PathVariable String category);
}
