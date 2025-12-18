package com.piyal.HotelRatingSystem.service;

import com.piyal.HotelRatingSystem.entities.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {

    // create user
    User createUser();

    // get all User
    List<User> getAllUser();

    // get user by id
    User getUserById(String userId);

    // update user

    User updateUser(User user);

    // delete user
    void deleteUser(String userId);
}
