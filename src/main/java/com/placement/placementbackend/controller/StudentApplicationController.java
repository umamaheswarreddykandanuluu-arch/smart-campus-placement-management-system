package com.placement.placementbackend.controller;

import com.placement.placementbackend.dto.ApplicationResponse;
import com.placement.placementbackend.service.ApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@PreAuthorize("hasRole('STUDENT')")
public class StudentApplicationController {

    private final ApplicationService applicationService;

    public StudentApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping("/jobs/{jobId}/apply")
    @ResponseStatus(HttpStatus.CREATED)
    public ApplicationResponse apply(@PathVariable Long jobId,
                                     Authentication authentication) {
        return applicationService.apply(authentication.getName(), jobId);
    }

    @GetMapping("/applications")
    public List<ApplicationResponse> myApplications(Authentication authentication) {
        return applicationService.getMyApplications(authentication.getName());
    }
}