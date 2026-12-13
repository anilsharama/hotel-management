package com.example.Reting.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import com.example.Reting.Services.RetingService;
import com.example.Reting.model.Reting;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController 
@RequestMapping("/retings")
public class RetingController {
    

    private final RetingService retingService;

    public RetingController(RetingService retingService) {
        this.retingService = retingService;
    }

    @PostMapping
    public ResponseEntity<Reting> createReting(@RequestBody Reting reting) {
        return ResponseEntity.status(201).body(retingService.createReting(reting));
    }

    @GetMapping
    public ResponseEntity<List<Reting>> getRetings() {
        return ResponseEntity.ok(retingService.getRetings());
    }

    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<List<Reting>> getRetingsByHotelId(@PathVariable String hotelId) {
        return ResponseEntity.ok(retingService.getRetingsByHotelId(hotelId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Reting>> getRetingsByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(retingService.getRetingsByUserId(userId));
    }
}
