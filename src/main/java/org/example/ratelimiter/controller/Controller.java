package org.example.ratelimiter.controller;

import org.example.ratelimiter.ratelimiter.RateLimit;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/fixedwindow")
    @RateLimit //TODO add parameters here
    ResponseEntity<String> fixedWindowRateLimiterEndpoint() {
        return ResponseEntity.ok("Fixed window");
    }
}
