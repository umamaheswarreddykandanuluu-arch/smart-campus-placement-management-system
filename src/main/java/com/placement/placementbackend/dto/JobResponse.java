package com.placement.placementbackend.dto;

import com.placement.placementbackend.entity.JobStatus;
import com.placement.placementbackend.entity.JobType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record JobResponse(
        Long id,
        Long companyId,
        String companyName,
        String title,
        String description,
        BigDecimal salaryPackage,
        String location,
        JobType jobType,
        BigDecimal minCgpa,
        String eligibleDepartments,
        Integer graduationYear,
        LocalDate applicationDeadline,
        Integer vacancies,
        JobStatus status
) {}
