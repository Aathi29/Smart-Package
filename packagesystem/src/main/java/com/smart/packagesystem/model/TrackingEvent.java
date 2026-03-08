package com.smart.packagesystem.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "tracking_events")
public class TrackingEvent {

    @Id
    private String id;

    private String trackingId;

    private String status;

    private LocalDateTime timestamp;

}
