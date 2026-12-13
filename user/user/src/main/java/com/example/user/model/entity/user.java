package com.example.user.model.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.persistence.Transient;


@Getter 
@Setter 
@AllArgsConstructor
@NoArgsConstructor 
@Entity 
@Table (name="user")
public class user {
    @Id 

    @Column(name = "id")
    private Long id;

    @Column (name = "name")
    private String name;

    @Column (name = "email")
    private String email;

    @Column (name = "about")
    private String about;

    @Transient 
    private List<Map<String, Object>> ratings;
}
