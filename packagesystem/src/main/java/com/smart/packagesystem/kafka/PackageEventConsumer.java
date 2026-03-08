package com.smart.packagesystem.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.smart.packagesystem.model.PackageEvent;
import com.smart.packagesystem.service.NotificationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PackageEventConsumer {

    private final NotificationService notificationService;

    @KafkaListener(topics = "package-status-update")
    public void processPackageEvent(PackageEvent event) {

        String message = "Package " + event.getTrackingId() + " is " + event.getStatus();

        notificationService.createNotification("USER_ID", message);

    }

}
