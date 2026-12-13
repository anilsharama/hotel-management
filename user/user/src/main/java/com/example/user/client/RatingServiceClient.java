package com.example.user.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Map;

@FeignClient(name = "RATING-SERVICE", path = "/retings")
public interface RatingServiceClient {

    @GetMapping("/user/{userId}")
    List<Map<String, Object>> getRatingsByUserId(@PathVariable("userId") String userId);
}
