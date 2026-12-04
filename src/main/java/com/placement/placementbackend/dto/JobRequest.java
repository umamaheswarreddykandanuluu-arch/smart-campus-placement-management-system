package com.placement.placementbackend.dto;

import com.placement.placementbackend.entity.JobType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record JobRequest(
        String title,
        String description,
        BigDecimal salaryPackage,
        String location,
        JobType jobType,
        BigDecimal minCgpa,
        String eligibleDepartments,
        Integer graduationYear,
        LocalDate applicationDeadline,
        Integer vacancies
) {}
