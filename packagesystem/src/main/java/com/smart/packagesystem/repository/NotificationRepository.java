package com.smart.packagesystem.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.smart.packagesystem.model.Notification;

import java.util.List;

public interface NotificationRepository extends MongoRepository<Notification, String> {

    // Get all notifications for a user
    List<Notification> findByUserId(String userId);

    // Find notifications containing specific message
    List<Notification> findByMessageContaining(String keyword);

    // Find notifications by user and message keyword
    List<Notification> findByUserIdAndMessageContaining(String userId, String keyword);

    // Delete notifications by user
    void deleteByUserId(String userId);

    // Count notifications for a user
    long countByUserId(String userId);

}
