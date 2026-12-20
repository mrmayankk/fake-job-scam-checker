package com.mayank.scam_checker.controller;

import com.mayank.scam_checker.dto.CheckRequest;
import com.mayank.scam_checker.dto.CheckResponse;
import com.mayank.scam_checker.service.ScamCheckService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/checks")
public class CheckController {

    private final ScamCheckService service;

    public CheckController(ScamCheckService service) {
        this.service = service;
    }

    @PostMapping
    public CheckResponse check(@Valid @RequestBody CheckRequest request) {
        return service.check(request);
    }
}