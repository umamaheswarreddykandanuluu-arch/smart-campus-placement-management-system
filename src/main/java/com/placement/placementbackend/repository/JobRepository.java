package com.placement.placementbackend.repository;

import com.placement.placementbackend.entity.CompanyProfile;
import com.placement.placementbackend.entity.Job;
import com.placement.placementbackend.entity.JobStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByCompanyOrderByCreatedAtDesc(CompanyProfile company);

    List<Job> findByStatusAndApplicationDeadlineGreaterThanEqualOrderByCreatedAtDesc(
            JobStatus status, LocalDate date);
    List<Job> findByStatusOrderByCreatedAtDesc(JobStatus status);
}