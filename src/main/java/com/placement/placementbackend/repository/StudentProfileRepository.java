package com.placement.placementbackend.repository;

import com.placement.placementbackend.entity.StudentProfile;
import com.placement.placementbackend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentProfileRepository extends JpaRepository<StudentProfile, Long> {

    Optional<StudentProfile> findByUserId(Long userId);

    Optional<StudentProfile> findByUser(User user);
}