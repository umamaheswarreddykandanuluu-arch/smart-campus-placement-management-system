package com.placement.placementbackend.controller;

import com.placement.placementbackend.dto.JobResponse;
import com.placement.placementbackend.entity.JobStatus;
import com.placement.placementbackend.service.JobService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/jobs")
@PreAuthorize("hasRole('ADMIN')")
public class AdminJobController {

    private final JobService jobService;

    public AdminJobController(JobService jobService) {
        this.jobService = jobService;
    }

    // GET /api/admin/jobs?status=PENDING
    @GetMapping
    public List<JobResponse> getJobs(@RequestParam(defaultValue = "PENDING") JobStatus status) {
        return jobService.getJobsByStatus(status);
    }

    // PUT /api/admin/jobs/{id}/approve
    @PutMapping("/{id}/approve")
    public JobResponse approve(@PathVariable Long id) {
        return jobService.updateStatus(id, JobStatus.APPROVED);
    }

    // PUT /api/admin/jobs/{id}/reject
    @PutMapping("/{id}/reject")
    public JobResponse reject(@PathVariable Long id) {
        return jobService.updateStatus(id, JobStatus.REJECTED);
    }
}
