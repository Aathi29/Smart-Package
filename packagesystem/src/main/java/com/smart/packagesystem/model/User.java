package com.smart.packagesystem.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "users")
public class User {

    @Id
    private String id;

    private String name;

    private String email;

    private String provider;   // GOOGLE or GITHUB

    private String providerId; // OAuth2 provider user id

    private LocalDateTime createdAt;

}
