package com.placement.placementbackend.service;

import com.placement.placementbackend.dto.JobRequest;
import com.placement.placementbackend.dto.JobResponse;
import com.placement.placementbackend.entity.CompanyProfile;
import com.placement.placementbackend.entity.Job;
import com.placement.placementbackend.entity.JobStatus;
import com.placement.placementbackend.entity.User;
import com.placement.placementbackend.repository.CompanyProfileRepository;
import com.placement.placementbackend.repository.JobRepository;
import com.placement.placementbackend.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;
    private final CompanyProfileRepository companyRepository;
    private final UserRepository userRepository;

    public JobService(JobRepository jobRepository,
                      CompanyProfileRepository companyRepository,
                      UserRepository userRepository) {
        this.jobRepository = jobRepository;
        this.companyRepository = companyRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public JobResponse createJob(String email, JobRequest req) {
        validate(req);
        CompanyProfile company = findCompany(email);

        Job job = new Job();
        job.setCompany(company);
        job.setTitle(req.title());
        job.setDescription(req.description());
        job.setSalaryPackage(req.salaryPackage());
        job.setLocation(req.location());
        job.setJobType(req.jobType());
        job.setMinCgpa(req.minCgpa());
        job.setEligibleDepartments(req.eligibleDepartments());
        job.setGraduationYear(req.graduationYear());
        job.setApplicationDeadline(req.applicationDeadline());
        job.setVacancies(req.vacancies());
        job.setStatus(JobStatus.PENDING);

        return toResponse(jobRepository.save(job));
    }

    @Transactional(readOnly = true)
    public List<JobResponse> getMyJobs(String email) {
        CompanyProfile company = findCompany(email);
        return jobRepository.findByCompanyOrderByCreatedAtDesc(company)
                .stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<JobResponse> getOpenJobs() {
        return jobRepository
                .findByStatusAndApplicationDeadlineGreaterThanEqualOrderByCreatedAtDesc(
                        JobStatus.APPROVED, LocalDate.now())
                .stream().map(this::toResponse).toList();
    }
    @Transactional(readOnly = true)
    public List<JobResponse> getJobsByStatus(JobStatus status) {
        return jobRepository.findByStatusOrderByCreatedAtDesc(status)
                .stream().map(this::toResponse).toList();
    }

    @Transactional
    public JobResponse updateStatus(Long jobId, JobStatus newStatus) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Job not found"));
        job.setStatus(newStatus);
        return toResponse(jobRepository.save(job));
    }
    private void validate(JobRequest r) {
        if (r.title() == null || r.title().isBlank()) {
            throw bad("Title is required");
        }
        if (r.description() == null || r.description().isBlank()) {
            throw bad("Description is required");
        }
        if (r.jobType() == null) {
            throw bad("Job type is required");
        }
        if (r.minCgpa() == null || r.minCgpa().compareTo(BigDecimal.ZERO) < 0
                || r.minCgpa().compareTo(BigDecimal.TEN) > 0) {
            throw bad("Min CGPA must be between 0 and 10");
        }
        if (r.applicationDeadline() == null || r.applicationDeadline().isBefore(LocalDate.now())) {
            throw bad("Application deadline must be today or later");
        }
        if (r.vacancies() == null || r.vacancies() < 1) {
            throw bad("Vacancies must be at least 1");
        }
    }

    private ResponseStatusException bad(String msg) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, msg);
    }

    private CompanyProfile findCompany(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));
        return companyRepository.findByUser(user)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Create your company profile first"));
    }

    private JobResponse toResponse(Job j) {
        return new JobResponse(
                j.getId(), j.getCompany().getId(), j.getCompany().getCompanyName(),
                j.getTitle(), j.getDescription(), j.getSalaryPackage(), j.getLocation(),
                j.getJobType(), j.getMinCgpa(), j.getEligibleDepartments(),
                j.getGraduationYear(), j.getApplicationDeadline(), j.getVacancies(),
                j.getStatus());
    }
}
