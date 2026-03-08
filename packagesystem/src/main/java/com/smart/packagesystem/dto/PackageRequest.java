package com.smart.packagesystem.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PackageRequest {

    @NotBlank(message = "User ID is required")
    private String userId;

    @NotBlank(message = "Sender address is required")
    private String senderAddress;

    @NotBlank(message = "Receiver address is required")
    private String receiverAddress;

    @NotBlank(message = "Package description is required")
    private String description;

    @NotBlank(message = "Receiver name is required")
    private String receiverName;

}
