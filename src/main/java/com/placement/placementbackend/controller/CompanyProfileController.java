package com.placement.placementbackend.controller;

import com.placement.placementbackend.dto.CompanyProfileRequest;
import com.placement.placementbackend.dto.CompanyProfileResponse;
import com.placement.placementbackend.service.CompanyProfileService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/company/profile")
@PreAuthorize("hasRole('COMPANY')")
public class CompanyProfileController {

    private final CompanyProfileService profileService;

    public CompanyProfileController(CompanyProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping
    public CompanyProfileResponse getMyProfile(Authentication authentication) {
        return profileService.getMyProfile(authentication.getName());
    }

    @PutMapping
    public CompanyProfileResponse saveMyProfile(Authentication authentication,
                                                @RequestBody CompanyProfileRequest request) {
        return profileService.saveMyProfile(authentication.getName(), request);
    }
}
