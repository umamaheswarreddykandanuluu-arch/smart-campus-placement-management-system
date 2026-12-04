package com.placement.placementbackend.repository;

import com.placement.placementbackend.entity.CompanyProfile;
import com.placement.placementbackend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CompanyProfileRepository extends JpaRepository<CompanyProfile, Long> {

    Optional<CompanyProfile> findByUserId(Long userId);

    Optional<CompanyProfile> findByUser(User user);
}