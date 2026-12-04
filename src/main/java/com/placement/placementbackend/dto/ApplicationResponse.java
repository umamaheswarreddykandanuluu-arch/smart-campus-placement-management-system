package com.placement.placementbackend.dto;

import com.placement.placementbackend.entity.Application;
import com.placement.placementbackend.entity.ApplicationStatus;

import java.time.LocalDateTime;

public record ApplicationResponse(
        Long id,
        Long jobId,
        String jobTitle,
        ApplicationStatus status,
        String remarks,
        LocalDateTime appliedAt
) {
    public static ApplicationResponse from(Application application) {
        return new ApplicationResponse(
                application.getId(),
                application.getJob().getId(),
                application.getJob().getTitle(),
                application.getStatus(),
                application.getRemarks(),
                application.getAppliedAt()
        );
    }
}
