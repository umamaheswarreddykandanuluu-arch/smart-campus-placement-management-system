package com.placement.placementbackend.service;

import com.placement.placementbackend.dto.CompanyProfileRequest;
import com.placement.placementbackend.dto.CompanyProfileResponse;
import com.placement.placementbackend.entity.CompanyProfile;
import com.placement.placementbackend.entity.User;
import com.placement.placementbackend.repository.CompanyProfileRepository;
import com.placement.placementbackend.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CompanyProfileService {

    private final CompanyProfileRepository profileRepository;
    private final UserRepository userRepository;

    public CompanyProfileService(CompanyProfileRepository profileRepository,
                                 UserRepository userRepository) {
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public CompanyProfileResponse getMyProfile(String email) {
        User user = findUser(email);
        CompanyProfile profile = profileRepository.findByUser(user)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Profile not created yet"));
        return toResponse(profile);
    }

    @Transactional
    public CompanyProfileResponse saveMyProfile(String email, CompanyProfileRequest req) {
        if (req.companyName() == null || req.companyName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Company name is required");
        }

        User user = findUser(email);
        CompanyProfile profile = profileRepository.findByUser(user)
                .orElseGet(() -> {
                    CompanyProfile p = new CompanyProfile();
                    p.setUser(user);
                    return p;
                });

        profile.setCompanyName(req.companyName());
        profile.setIndustry(req.industry());
        profile.setWebsite(req.website());
        profile.setDescription(req.description());
        profile.setLocation(req.location());
        profile.setContactPerson(req.contactPerson());
        profile.setContactPhone(req.contactPhone());
        profile.setLogoUrl(req.logoUrl());

        return toResponse(profileRepository.save(profile));
    }

    private User findUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));
    }

    private CompanyProfileResponse toResponse(CompanyProfile p) {
        return new CompanyProfileResponse(
                p.getId(), p.getCompanyName(), p.getIndustry(), p.getWebsite(),
                p.getDescription(), p.getLocation(), p.getContactPerson(),
                p.getContactPhone(), p.getLogoUrl());
    }
}
