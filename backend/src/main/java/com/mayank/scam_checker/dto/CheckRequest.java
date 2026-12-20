package com.mayank.scam_checker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record CheckRequest(
        @NotBlank(message = "Company ka naam zaroori hai")
        String company,
        @NotBlank(message = "Role ka naam zaroori hai")
        String role,


        @PositiveOrZero(message = "Salary minus mein nahi ho sakti")
        Double salaryLpa,

        @NotBlank(message = "Job message zaroori hai — bina message ke check nahi hoga")
        @Size(max = 5000, message = "Message bahut lamba hai")
        String message,

        String contactEmail,
        String link
) {}