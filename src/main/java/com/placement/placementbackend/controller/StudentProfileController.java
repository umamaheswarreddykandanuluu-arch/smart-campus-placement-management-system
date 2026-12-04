package com.placement.placementbackend.controller;

import com.placement.placementbackend.dto.StudentProfileRequest;
import com.placement.placementbackend.dto.StudentProfileResponse;
import com.placement.placementbackend.service.StudentProfileService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student/profile")
@PreAuthorize("hasRole('STUDENT')")
public class StudentProfileController {

    private final StudentProfileService profileService;

    public StudentProfileController(StudentProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping
    public StudentProfileResponse getMyProfile(Authentication authentication) {
        return profileService.getMyProfile(authentication.getName());
    }

    @PutMapping
    public StudentProfileResponse saveMyProfile(Authentication authentication,
                                                @RequestBody StudentProfileRequest request) {
        return profileService.saveMyProfile(authentication.getName(), request);
    }
}
