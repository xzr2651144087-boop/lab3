package com.example.identityverification.controller;

import com.example.identityverification.model.VerificationRequest;
import com.example.identityverification.model.VerificationResult;
import com.example.identityverification.service.VerificationService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class VerificationController {

    private final VerificationService verificationService;

    public VerificationController(VerificationService verificationService) {
        this.verificationService = verificationService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/api/verify")
    @ResponseBody
    public VerificationResult verify(@RequestBody VerificationRequest request) {
        return verificationService.verify(request);
    }
}
