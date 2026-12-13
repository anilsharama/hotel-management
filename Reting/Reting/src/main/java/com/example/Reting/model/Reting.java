package com.example.Reting.model;

import lombok.Getter;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@AllArgsConstructor
@NoArgsConstructor
@Document  
public class Reting {

    @Id 
    private String retingId;
    private String userId;
    private String hotelId;
    private int rating;
    private String feedback;
}
