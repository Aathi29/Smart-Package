package com.smart.packagesystem.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smart.packagesystem.model.Shipment;
import com.smart.packagesystem.service.PackageService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/packages")
@RequiredArgsConstructor
public class PackageController {

    private final PackageService packageService;

    @PostMapping("/create")
    public Shipment createPackage(@RequestParam String userId) {

        return packageService.createPackage(userId);

    }

    @PutMapping("/status")
    public Shipment updateStatus(@RequestParam String trackingId,
            @RequestParam String status) {

        return packageService.updateStatus(trackingId, status);

    }

}
