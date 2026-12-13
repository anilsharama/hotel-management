package com.example.user.Services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.user.client.HotelServiceClient;
import com.example.user.client.RatingServiceClient;
import com.example.user.exceptation.SourceNotFoundExceptation;
import com.example.user.model.entity.user;
import com.example.user.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RatingServiceClient ratingServiceClient;
    private final HotelServiceClient hotelServiceClient;

    public UserService( UserRepository userRepository,RatingServiceClient ratingServiceClient,HotelServiceClient hotelServiceClient) {
        this.userRepository = userRepository;
        this.ratingServiceClient = ratingServiceClient;
        this.hotelServiceClient = hotelServiceClient;
    }

    public user saveUser(user user) {
        return userRepository.save(user);
    }

    public List<user> getAllUsers() {
        return userRepository.findAll();
    }

    public user getUserById(Long id) {
        user foundUser = userRepository.findById(id)
                .orElseThrow(() -> new SourceNotFoundExceptation("User not found with id: " + id));
        List<Map<String, Object>> ratings = ratingServiceClient.getRatingsByUserId(id.toString());
        List<Map<String, Object>> enrichedRatings = new ArrayList<>();

        for (Map<String, Object> rating : ratings) {
            Object hotelIdValue = rating.get("hotelId");
            if (!(hotelIdValue instanceof String)) {
                throw new IllegalStateException("Rating response does not contain a valid hotelId");
            }
            String hotelId = (String) hotelIdValue;
            if (hotelId.isBlank()) {
                throw new IllegalStateException("Rating response does not contain a valid hotelId");
            }

            Map<String, Object> enrichedRating = new HashMap<>(rating);
            enrichedRating.put("hotel", hotelServiceClient.getHotelById(hotelId));
            enrichedRatings.add(enrichedRating);
        }

        foundUser.setRatings(enrichedRatings);
        return foundUser;
    }
}
