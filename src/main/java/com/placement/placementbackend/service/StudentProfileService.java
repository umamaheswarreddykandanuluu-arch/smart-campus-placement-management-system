package com.placement.placementbackend.service;

import com.placement.placementbackend.dto.StudentProfileRequest;
import com.placement.placementbackend.dto.StudentProfileResponse;
import com.placement.placementbackend.entity.StudentProfile;
import com.placement.placementbackend.entity.User;
import com.placement.placementbackend.repository.StudentProfileRepository;
import com.placement.placementbackend.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class StudentProfileService {

    private final StudentProfileRepository profileRepository;
    private final UserRepository userRepository;

    public StudentProfileService(StudentProfileRepository profileRepository,
                                 UserRepository userRepository) {
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public StudentProfileResponse getMyProfile(String email) {
        User user = findUser(email);
        StudentProfile profile = profileRepository.findByUser(user)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Profile not created yet"));
        return toResponse(profile);
    }

    @Transactional
    public StudentProfileResponse saveMyProfile(String email, StudentProfileRequest req) {
        if (req.fullName() == null || req.fullName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Full name is required");
        }

        User user = findUser(email);
        StudentProfile profile = profileRepository.findByUser(user)
                .orElseGet(() -> {
                    StudentProfile p = new StudentProfile();
                    p.setUser(user);
                    return p;
                });

        profile.setFullName(req.fullName());
        profile.setRollNumber(req.rollNumber());
        profile.setPhone(req.phone());
        profile.setDepartment(req.department());
        profile.setGraduationYear(req.graduationYear());
        profile.setCgpa(req.cgpa());
        profile.setDateOfBirth(req.dateOfBirth());
        profile.setAddress(req.address());
        profile.setLinkedinUrl(req.linkedinUrl());
        profile.setGithubUrl(req.githubUrl());
        profile.setProfileCompletion(calculateCompletion(profile));

        return toResponse(profileRepository.save(profile));
    }

    private User findUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));
    }

    private int calculateCompletion(StudentProfile p) {
        Object[] fields = {
                p.getFullName(), p.getRollNumber(), p.getPhone(), p.getDepartment(),
                p.getGraduationYear(), p.getCgpa(), p.getDateOfBirth(),
                p.getAddress(), p.getLinkedinUrl(), p.getGithubUrl()
        };
        int filled = 0;
        for (Object f : fields) {
            if (f != null && !(f instanceof String s && s.isBlank())) {
                filled++;
            }
        }
        return filled * 100 / fields.length;
    }

    private StudentProfileResponse toResponse(StudentProfile p) {
        return new StudentProfileResponse(
                p.getId(), p.getFullName(), p.getRollNumber(), p.getPhone(),
                p.getDepartment(), p.getGraduationYear(), p.getCgpa(),
                p.getDateOfBirth(), p.getAddress(), p.getLinkedinUrl(),
                p.getGithubUrl(), p.getProfileCompletion());
    }
}
