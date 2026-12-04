package com.placement.placementbackend.dto;

public record CompanyProfileResponse(
        Long id,
        String companyName,
        String industry,
        String website,
        String description,
        String location,
        String contactPerson,
        String contactPhone,
        String logoUrl
) {}
