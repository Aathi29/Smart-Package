package com.smart.packagesystem.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "packages")
public class Shipment {

    @Id
    private String id;

    private String trackingId;

    private String userId;

    private String status;

}
