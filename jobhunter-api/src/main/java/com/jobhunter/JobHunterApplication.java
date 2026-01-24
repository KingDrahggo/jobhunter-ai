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
    public String health() {
        System.out.println("Health check called!");
        return "JobHunter API is running! (Version: Debug-1)";
    }
}
