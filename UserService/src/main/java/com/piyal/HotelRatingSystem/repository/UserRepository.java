package com.piyal.HotelRatingSystem.repository;

import com.piyal.HotelRatingSystem.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,String> {
}
