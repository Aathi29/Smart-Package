package com.smart.packagesystem.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.smart.packagesystem.model.PackageEvent;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PackageEventProducer {

    private final KafkaTemplate<String, PackageEvent> kafkaTemplate;

    public void sendPackageEvent(PackageEvent event) {

        kafkaTemplate.send("package-status-update", event);

    }

}
