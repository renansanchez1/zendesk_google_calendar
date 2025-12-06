package com.example.zendesk_calendar.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.zendesk_calendar.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
