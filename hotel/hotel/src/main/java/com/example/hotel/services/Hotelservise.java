package com.example.hotel.services;

import org.springframework.stereotype.Service;
import com.example.hotel.repository.HotelRepository;
import com.example.hotel.model.Hotel;
import java.util.List;
import com.example.hotel.exception.SourceNotFoundException;


@Service 
public class Hotelservise {

    private final HotelRepository hotelRepository;
    

    public Hotelservise(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public Hotel saveHotel(Hotel hotel){
        return hotelRepository.save(hotel);
    }

    public List<Hotel> getAllHotels(){
        return hotelRepository.findAll();
    }

    public Hotel getHotelById(String id){
        return hotelRepository.findById(id).orElseThrow(()-> new SourceNotFoundException("Hotel not found with id: " + id));
    }

}
