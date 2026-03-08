package com.smart.packagesystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.smart.packagesystem.model.Shipment;

public interface PackageRepository extends MongoRepository<Shipment, String> {

    Optional<Shipment> findByTrackingId(String trackingId);

    List<Shipment> findByUserId(String userId);

    List<Shipment> findByStatus(String status);

    List<Shipment> findByUserIdAndStatus(String userId, String status);

    boolean existsByTrackingId(String trackingId);

    void deleteByTrackingId(String trackingId);

}
