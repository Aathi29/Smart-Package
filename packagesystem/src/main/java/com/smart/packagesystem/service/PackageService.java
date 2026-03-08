package com.smart.packagesystem.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.smart.packagesystem.kafka.PackageEventProducer;
import com.smart.packagesystem.model.PackageEvent;
import com.smart.packagesystem.model.Shipment;
import com.smart.packagesystem.model.TrackingEvent;
import com.smart.packagesystem.repository.PackageRepository;
import com.smart.packagesystem.repository.TrackingEventRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PackageService {

    private final PackageRepository packageRepository;
    private final TrackingEventRepository trackingEventRepository;
    private final PackageEventProducer producer;

    public Shipment createPackage(String userId) {

        Shipment shipment = new Shipment();

        shipment.setTrackingId(UUID.randomUUID().toString());
        shipment.setUserId(userId);
        shipment.setStatus("CREATED");

        packageRepository.save(shipment);

        // Save first tracking event
        TrackingEvent eventHistory = new TrackingEvent();
        eventHistory.setTrackingId(shipment.getTrackingId());
        eventHistory.setStatus("CREATED");
        eventHistory.setTimestamp(LocalDateTime.now());

        trackingEventRepository.save(eventHistory);

        return shipment;
    }

    public Shipment updateStatus(String trackingId, String status) {

        Shipment pkg = packageRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Package not found"));

        pkg.setStatus(status);

        packageRepository.save(pkg);

        // Save tracking history
        TrackingEvent eventHistory = new TrackingEvent();
        eventHistory.setTrackingId(trackingId);
        eventHistory.setStatus(status);
        eventHistory.setTimestamp(LocalDateTime.now());

        trackingEventRepository.save(eventHistory);

        // Send Kafka event
        PackageEvent event = new PackageEvent();
        event.setTrackingId(trackingId);
        event.setStatus(status);

        producer.sendPackageEvent(event);

        return pkg;
    }
}
