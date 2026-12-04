package com.placement.placementbackend.controller;

import com.placement.placementbackend.dto.JobRequest;
import com.placement.placementbackend.dto.JobResponse;
import com.placement.placementbackend.service.JobService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/company/jobs")
@PreAuthorize("hasRole('COMPANY')")
public class CompanyJobController {

    private final JobService jobService;

    public CompanyJobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobResponse createJob(Authentication authentication, @RequestBody JobRequest request) {
        return jobService.createJob(authentication.getName(), request);
    }

    @GetMapping
    public List<JobResponse> myJobs(Authentication authentication) {
        return jobService.getMyJobs(authentication.getName());
    }
}
