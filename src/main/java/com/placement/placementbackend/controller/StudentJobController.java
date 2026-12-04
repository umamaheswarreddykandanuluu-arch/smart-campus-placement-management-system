package com.placement.placementbackend.controller;

import com.placement.placementbackend.dto.JobResponse;
import com.placement.placementbackend.service.JobService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/student/jobs")
@PreAuthorize("hasRole('STUDENT')")
public class StudentJobController {

    private final JobService jobService;

    public StudentJobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping
    public List<JobResponse> openJobs() {
        return jobService.getOpenJobs();
    }
}
