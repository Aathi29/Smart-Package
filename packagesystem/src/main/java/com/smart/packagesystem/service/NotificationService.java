package com.smart.packagesystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.smart.packagesystem.model.Notification;
import com.smart.packagesystem.repository.NotificationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public Notification createNotification(String userId, String message) {

        Notification notification = new Notification();

        notification.setUserId(userId);
        notification.setMessage(message);

        return notificationRepository.save(notification);
    }

    public List<Notification> getUserNotifications(String userId) {

        return notificationRepository.findByUserId(userId);
    }

}
