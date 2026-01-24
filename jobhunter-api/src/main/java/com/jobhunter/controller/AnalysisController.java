package com.jobhunter.controller;

import com.jobhunter.model.AnalysisResponse;
import com.jobhunter.model.CoverLetterResponse;
import com.jobhunter.service.JobAnalysisService;
import com.jobhunter.service.ResumeParserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = { "http://localhost:5173", "http://localhost:3000",
        "https://jobhunter-web.onrender.com" }, allowCredentials = "true")
public class AnalysisController {

    @Autowired
    private ResumeParserService resumeParserService;

    @Autowired
    private JobAnalysisService jobAnalysisService;

    @PostMapping("/analyze")
    public ResponseEntity<?> analyzeResume(
            @RequestParam("resume") MultipartFile resume,
            @RequestParam("jobDescription") String jobDescription) {

        try {
            // Validate inputs
            if (resume.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(createErrorResponse("Resume file is required"));
            }

            if (jobDescription == null || jobDescription.trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(createErrorResponse("Job description is required"));
            }

            // Extract text from resume
            String resumeText = resumeParserService.extractText(resume);

            // Analyze with AI
            AnalysisResponse analysis = jobAnalysisService.analyzeResume(resumeText, jobDescription);

            return ResponseEntity.ok(analysis);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(createErrorResponse(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Failed to analyze resume: " + e.getMessage()));
        }
    }

    @PostMapping("/cover-letter")
    public ResponseEntity<?> generateCoverLetter(
            @RequestParam(value = "resume", required = false) MultipartFile resume,
            @RequestParam(value = "resumeText", required = false) String resumeText,
            @RequestParam("jobDescription") String jobDescription) {

        try {
            // Validate inputs
            if ((resume == null || resume.isEmpty()) && (resumeText == null || resumeText.trim().isEmpty())) {
                return ResponseEntity.badRequest()
                        .body(createErrorResponse("Either resume file or resume text is required"));
            }

            if (jobDescription == null || jobDescription.trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(createErrorResponse("Job description is required"));
            }

            // Extract text if file provided, otherwise use provided text
            String finalResumeText;
            if (resumeText != null && !resumeText.trim().isEmpty()) {
                finalResumeText = resumeText;
            } else {
                finalResumeText = resumeParserService.extractText(resume);
            }

            // Generate cover letter with AI
            CoverLetterResponse coverLetter = jobAnalysisService.generateCoverLetter(finalResumeText, jobDescription);

            return ResponseEntity.ok(coverLetter);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(createErrorResponse(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Failed to generate cover letter: " + e.getMessage()));
        }
    }

    @PostMapping("/rewrite")
    public ResponseEntity<?> rewriteResume(
            @RequestParam("resume") MultipartFile resume,
            @RequestParam("jobDescription") String jobDescription) {

        try {
            // Validate inputs
            if (resume.isEmpty() || jobDescription == null || jobDescription.trim().isEmpty()) {
                return ResponseEntity.badRequest().body(createErrorResponse("Resume and Job Description are required"));
            }

            // Extract text
            String resumeText = resumeParserService.extractText(resume);

            // Rewrite with AI
            String rewrittenText = jobAnalysisService.rewriteResume(resumeText, jobDescription);

            Map<String, String> response = new HashMap<>();
            response.put("text", rewrittenText);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Failed to rewrite resume: " + e.getMessage()));
        }
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "JobHunter API");
        return ResponseEntity.ok(response);
    }

    private Map<String, String> createErrorResponse(String message) {
        Map<String, String> error = new HashMap<>();
        error.put("message", message);
        return error;
    }
}
