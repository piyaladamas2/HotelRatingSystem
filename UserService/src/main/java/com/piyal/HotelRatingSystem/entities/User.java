package com.piyal.HotelRatingSystem.entities;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class User {

    private String userId;
    private String name;
    private String email;
    private String phoneNumber;
    private String address;
}
