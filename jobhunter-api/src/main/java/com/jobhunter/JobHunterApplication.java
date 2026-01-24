package com.jobhunter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@org.springframework.context.annotation.ComponentScan("com.jobhunter")
@org.springframework.web.bind.annotation.RestController
public class JobHunterApplication {

    public static void main(String[] args) {
        System.out.println("STARTING JOBHUNTER API...");
        System.out.println("PORT ENV VAR: " + System.getenv("PORT"));
        SpringApplication.run(JobHunterApplication.class, args);
        System.out.println("JOBHUNTER API STARTED SAFELY.");
    }

    @org.springframework.web.bind.annotation.GetMapping("/")
    public String rootHealth() {
        System.out.println("Root endpoint [ / ] requested");
        return "JobHunter API status: RUNNING (Version: Consolidated-Debug-V3)";
    }

    @org.springframework.web.bind.annotation.GetMapping("/api/health")
    public java.util.Map<String, String> apiHealth() {
        System.out.println("API Health endpoint [ /api/health ] requested");
        java.util.Map<String, String> response = new java.util.HashMap<>();
        response.put("status", "UP");
        response.put("service", "JobHunter API (Consolidated Check)");
        return response;
    }
}
