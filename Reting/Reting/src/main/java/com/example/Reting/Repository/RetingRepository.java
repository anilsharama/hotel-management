package com.example.Reting.Repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.Reting.model.Reting;
import java.util.List;

public interface RetingRepository extends MongoRepository<Reting, String> {
    

    List<Reting> findByHotelId(String hotelId);
     List<Reting> findByUserId(String userId);
}
