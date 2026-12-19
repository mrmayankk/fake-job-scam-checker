package com.mayank.scam_checker.dto;

public record CheckRequest(
        String company,
        String role,
        Double salaryLpa,
        String message,
        String contactEmail,
        String link
) {}