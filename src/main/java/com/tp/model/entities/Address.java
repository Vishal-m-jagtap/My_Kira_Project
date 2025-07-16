package com.tp.model.entities;
import jakarta.persistence.*;
import lombok.*;
import org.apache.catalina.User;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String flatNumber;
    private String building;
    private String apartment;
    private String area;
    private String landmark;
    private String city;
    private String state;
    private String country;
    private String pinCode;
    private String name;
    private String mobileNumber;


}
