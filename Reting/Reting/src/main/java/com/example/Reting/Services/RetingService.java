package com.example.Reting.Services;

import org.springframework.stereotype.Service;
import com.example.Reting.Repository.RetingRepository;
import com.example.Reting.model.Reting;
import java.util.List;

@Service 
public class RetingService {

    private final RetingRepository retingRepository;

    public RetingService(RetingRepository retingRepository) {
        this.retingRepository = retingRepository;
    }

    public Reting createReting(Reting reting) {
        return retingRepository.save(reting);
    }

    public List<Reting> getRetings() {
        return retingRepository.findAll();
    }
    public List<Reting> getRetingsByHotelId(String hotelId) {
        return retingRepository.findByHotelId(hotelId);
    }
    public List<Reting> getRetingsByUserId(String userId) {
        return retingRepository.findByUserId(userId);
    }

    
}
