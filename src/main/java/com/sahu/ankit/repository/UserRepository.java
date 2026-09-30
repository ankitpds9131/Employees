package com.sahu.ankit.repository;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sahu.ankit.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

}
