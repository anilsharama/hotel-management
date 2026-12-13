package com.example.user.Services;

import com.example.user.client.HotelServiceClient;
import com.example.user.client.RatingServiceClient;
import com.example.user.model.entity.user;
import com.example.user.repository.UserRepository;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @Test
    void getUserByIdAddsRatingsAndTheirHotels() {
        UserRepository userRepository = mock(UserRepository.class);
        RatingServiceClient ratingClient = mock(RatingServiceClient.class);
        HotelServiceClient hotelClient = mock(HotelServiceClient.class);

        user foundUser = new user();
        foundUser.setId(42L);
        foundUser.setName("Asha");
        foundUser.setEmail("asha@example.com");
        foundUser.setAbout("Traveler");

        Map<String, Object> rating = Map.of(
                "ratingId", "rating-1",
                "userId", "42",
                "hotelId", "hotel-1",
                "rating", 5,
                "feedback", "Great stay"
        );
        Map<String, Object> hotel = Map.of(
                "id", "hotel-1",
                "name", "Example Hotel",
                "location", "Pune",
                "about", "Central"
        );

        when(userRepository.findById(42L)).thenReturn(Optional.of(foundUser));
        when(ratingClient.getRatingsByUserId("42")).thenReturn(List.of(rating));
        when(hotelClient.getHotelById("hotel-1")).thenReturn(hotel);

        user response = new UserService(userRepository, ratingClient, hotelClient)
                .getUserById(42L);

        assertEquals("Asha", response.getName());
        assertEquals(1, response.getRatings().size());
        assertEquals(
                "Example Hotel",
                ((Map<?, ?>) response.getRatings().get(0).get("hotel")).get("name")
        );
        verify(hotelClient).getHotelById("hotel-1");
    }

    @Test
    void getUserByIdReturnsNoRatingsWhenRatingServiceReturnsEmptyList() {
        UserRepository userRepository = mock(UserRepository.class);
        RatingServiceClient ratingClient = mock(RatingServiceClient.class);
        HotelServiceClient hotelClient = mock(HotelServiceClient.class);

        user foundUser = new user();
        foundUser.setId(42L);
        when(userRepository.findById(42L)).thenReturn(Optional.of(foundUser));
        when(ratingClient.getRatingsByUserId("42")).thenReturn(List.of());

        user response = new UserService(userRepository, ratingClient, hotelClient)
                .getUserById(42L);

        assertEquals(List.of(), response.getRatings());
        verifyNoInteractions(hotelClient);
    }
}
