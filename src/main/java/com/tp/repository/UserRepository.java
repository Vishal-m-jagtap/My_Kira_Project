package com.tp.repository;


import com.tp.model.entities.User;
import com.tp.model.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Integer> {

    public User findUserByMobileNumber(String mobileNumber);

    // Case-insensitive email search using JPQL
    @Query("SELECT u FROM User u WHERE LOWER(u.email) = LOWER(:email)")
    User findUserByEmail(@Param("email") String email);

    Optional<User> findByEmail(String email);

//    Optional<User> findByEmail(@Email(message = "Invalid email format") @NotBlank(message = "Email is required") String email);

//    Optional<User> findByUserName(String username);

//    Optional<User> findByRole(UserRole role);
}

