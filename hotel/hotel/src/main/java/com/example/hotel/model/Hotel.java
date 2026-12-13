package com.example.hotel.model;

import javax.persistence.Entity;
import javax.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import javax.persistence.Id;

@AllArgsConstructor 
@NoArgsConstructor 
@Getter 
@Setter
@Entity
@Table (name = "hotel")
public class Hotel {

    @Id
    private String id;
    private String name;
    private String location;
    private String about;
    
}
