package com.todoapp.repository;

import com.todoapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// JpaRepository<User, Long>: entity type = User, primary key type = Long
// Spring Data generates all standard CRUD SQL at startup — no SQL code needed!
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring reads the method name and generates: SELECT * FROM users WHERE email = ?
    Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);

    // Generates: SELECT COUNT(*) > 0 FROM users WHERE email = ?
    boolean existsByEmail(String email);

    boolean existsByUsername(String username);
}