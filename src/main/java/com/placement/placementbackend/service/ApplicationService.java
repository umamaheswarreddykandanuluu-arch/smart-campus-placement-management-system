package com.placement.placementbackend.service;

import com.placement.placementbackend.dto.ApplicationResponse;
import com.placement.placementbackend.entity.Application;
import com.placement.placementbackend.entity.Job;
import com.placement.placementbackend.entity.JobStatus;
import com.placement.placementbackend.entity.StudentProfile;
import com.placement.placementbackend.entity.User;
import com.placement.placementbackend.repository.ApplicationRepository;
import com.placement.placementbackend.repository.JobRepository;
import com.placement.placementbackend.repository.StudentProfileRepository;
import com.placement.placementbackend.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final StudentProfileRepository profileRepository;
    private final UserRepository userRepository;

    public ApplicationService(ApplicationRepository applicationRepository,
                              JobRepository jobRepository,
                              StudentProfileRepository profileRepository,
                              UserRepository userRepository) {
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public ApplicationResponse apply(String email, Long jobId) {
        StudentProfile student = findStudent(email);

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Job not found"));

        if (job.getStatus() != JobStatus.APPROVED) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Job is not open for applications");
        }

        if (job.getApplicationDeadline() != null
                && job.getApplicationDeadline().isBefore(LocalDate.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Application deadline has passed");
        }

        if (applicationRepository.existsByStudentIdAndJobId(student.getId(), jobId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "You have already applied for this job");
        }

        Application application = new Application();
        application.setStudent(student);
        application.setJob(job);

        return ApplicationResponse.from(applicationRepository.save(application));
    }

    @Transactional(readOnly = true)
    public List<ApplicationResponse> getMyApplications(String email) {
        StudentProfile student = findStudent(email);
        return applicationRepository.findByStudentId(student.getId())
                .stream()
                .map(ApplicationResponse::from)
                .toList();
    }

    private StudentProfile findStudent(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));
        return profileRepository.findByUser(user)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Create your profile first"));
    }
}
