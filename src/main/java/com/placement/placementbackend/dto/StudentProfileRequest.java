package com.placement.placementbackend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record StudentProfileRequest(
        String fullName,
        String rollNumber,
        String phone,
        String department,
        Integer graduationYear,
        BigDecimal cgpa,
        LocalDate dateOfBirth,
        String address,
        String linkedinUrl,
        String githubUrl
) {}
