package com.jobhunter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@org.springframework.web.bind.annotation.RestController
public class JobHunterApplication {

    public static void main(String[] args) {
        SpringApplication.run(JobHunterApplication.class, args);
    }

    @org.springframework.web.bind.annotation.GetMapping("/")
    public String health() {
        return "JobHunter API is running!";
    }
}
