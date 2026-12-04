package com.placement.placementbackend.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/me")
    public String me(Authentication authentication) {
        return "Hello " + authentication.getName()
                + " | roles: " + authentication.getAuthorities();
    }

    @GetMapping("/student")
    @PreAuthorize("hasRole('STUDENT')")
    public String student() {
        return "Student area";
    }

    @GetMapping("/company")
    @PreAuthorize("hasRole('COMPANY')")
    public String company() {
        return "Company area";
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String admin() {
        return "Admin area";
    }
}