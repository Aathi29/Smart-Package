package com.smart.packagesystem.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.smart.packagesystem.model.TrackingEvent;

public interface TrackingEventRepository extends MongoRepository<TrackingEvent, String> {

    List<TrackingEvent> findByTrackingId(String trackingId);

}
