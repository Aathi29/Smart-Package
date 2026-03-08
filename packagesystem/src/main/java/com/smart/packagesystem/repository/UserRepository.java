package com.smart.packagesystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.smart.packagesystem.model.User;

public interface UserRepository extends MongoRepository<User, String> {

    // Find user by email
    Optional<User> findByEmail(String email);

    // Find user by OAuth provider (GOOGLE or GITHUB)
    List<User> findByProvider(String provider);

    // Check if email already exists
    boolean existsByEmail(String email);

    // Find user by name
    List<User> findByName(String name);
}
