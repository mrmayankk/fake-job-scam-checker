package com.mayank.scam_checker.dto;

import java.util.List;

public record CheckResponse(
        int score,
        String verdict,
        List<String> flags
) {}