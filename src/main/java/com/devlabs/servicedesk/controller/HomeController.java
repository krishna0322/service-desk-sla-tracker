package com.devlabs.servicedesk.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/api/health")
    public String checkHealth() {

        System.out.println("Service Desk Application is running!");
        return "Service Desk Application is running!";

    }
}