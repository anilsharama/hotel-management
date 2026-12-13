package com.example.user.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

@FeignClient(name = "HOTEL-SERVICE", path = "/api/hotels")
public interface HotelServiceClient {

    @GetMapping("/{id}")
    Map<String, Object> getHotelById(@PathVariable("id") String id);
}
