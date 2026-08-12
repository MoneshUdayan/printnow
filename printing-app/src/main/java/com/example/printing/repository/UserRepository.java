package com.example.printing.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.printing.model.User;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
    List<User> findByRole(String role);
}
