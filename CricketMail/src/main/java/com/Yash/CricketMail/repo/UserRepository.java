package com.Yash.CricketMail.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Yash.CricketMail.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}