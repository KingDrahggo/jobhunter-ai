package com.jobhunter.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobhunter.config.GeminiConfig;
import com.jobhunter.model.AnalysisResponse;
import com.jobhunter.model.CoverLetterResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class JobAnalysisService {

    @Autowired
    private GeminiConfig geminiConfig;

    @Autowired
    private SmartMockAIService smartMockAIService;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public AnalysisResponse analyzeResume(String resumeText, String jobDescription) {
        String prompt = String.format(
                "You are an ATS (Applicant Tracking System) expert. Analyze the following resume against the job description and provide:\n\n"
                        +
                        "1. A match score (0-100) indicating how well the resume matches the job\n" +
                        "2. A list of important keywords from the job description that are missing from the resume\n" +
                        "3. 3-5 specific suggestions to improve the resume for this job\n\n" +
                        "Resume:\n%s\n\n" +
                        "Job Description:\n%s\n\n" +
                        "Respond in this exact JSON format:\n" +
                        "{\n" +
                        "  \"matchScore\": <number 0-100>,\n" +
                        "  \"missingKeywords\": [\"keyword1\", \"keyword2\", ...],\n" +
                        "  \"suggestions\": [\"suggestion1\", \"suggestion2\", ...]\n" +
                        "}",
                resumeText, jobDescription);

        String aiResponse = callGeminiAPI(prompt);
        return parseAnalysisResponse(aiResponse);
    }

    public CoverLetterResponse generateCoverLetter(String resumeText, String jobDescription) {
        String prompt = String.format(
                "You are a professional career coach. Write a compelling cover letter based on the following resume and job description.\n\n"
                        +
                        "Resume:\n%s\n\n" +
                        "Job Description:\n%s\n\n" +
                        "Write a professional cover letter that:\n" +
                        "- Highlights relevant experience from the resume\n" +
                        "- Addresses key requirements from the job description\n" +
                        "- Shows enthusiasm for the role\n" +
                        "- Is concise (3-4 paragraphs)\n" +
                        "- Uses a professional tone\n\n" +
                        "Respond with ONLY the cover letter text, no JSON or additional formatting.",
                resumeText, jobDescription);

        String coverLetterText = callGeminiAPI(prompt);
        return new CoverLetterResponse(coverLetterText);
    }

    private String callGeminiAPI(String prompt) {
        try {
            String apiKey = geminiConfig.getApiKey();

            // Check if using mock key or empty key
            if (apiKey == null || apiKey.isEmpty() || "mock-key".equals(apiKey)) {
                System.out.println("No valid API key found (using " + apiKey + "). Switching to Smart Mock AI...");
                throw new IllegalStateException("Using mock key");
            }

            String url = "https://generativelanguage.googleapis.com/v1/models/gemini-1.5-flash:generateContent?key="
                    + apiKey;
            System.out.println("Calling Gemini API URL: " + url.replaceAll("key=.*", "key=HIDDEN"));

            Map<String, Object> requestBody = new HashMap<>();
            Map<String, Object> content = new HashMap<>();
            Map<String, String> part = new HashMap<>();
            part.put("text", prompt);
            content.put("parts", Collections.singletonList(part));
            requestBody.put("contents", Collections.singletonList(content));

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, request, String.class);

            JsonNode root = objectMapper.readTree(response.getBody());
            return root.path("candidates").get(0)
                    .path("content").path("parts").get(0)
                    .path("text").asText();

        } catch (Exception e) {
            System.err.println("GEMINI API ERROR: " + e.getMessage());
            // Fallback mock response for testing/demo purposes
            if (prompt.contains("match score")) {
                return "{\n" +
                        "  \"matchScore\": 85,\n" +
                        "  \"missingKeywords\": [\"Docker\", \"Kubernetes\", \"CI/CD\"],\n" +
                        "  \"suggestions\": [\n" +
                        "    \"Add specific examples of containerization experience\",\n" +
                        "    \"Highlight your experience with automated testing pipelines\",\n" +
                        "    \"Quantify your impact (e.g., 'Reduced deployment time by 40%')\"\n" +
                        "  ]\n" +
                        "}";
            } else if (prompt.contains("professional resume writer")
                    || prompt.contains("Rewrite the following resume")) {
                // This is a resume rewrite - throw exception so it uses SmartMockAIService
                throw new RuntimeException("Gemini API unavailable for resume rewrite");
            } else {
                System.out.println("Using Smart Mock AI for cover letter...");
                String resumeForLetter = "";
                String jobDescForLetter = "";
                if (prompt.contains("Resume:") && prompt.contains("Job Description:")) {
                    String[] parts = prompt.split("Resume:");
                    if (parts.length > 1) {
                        String[] resumeParts = parts[1].split("Job Description:");
                        if (resumeParts.length > 1) {
                            resumeForLetter = resumeParts[0].trim();
                            jobDescForLetter = resumeParts[1].trim();
                        }
                    }
                }
                return smartMockAIService.generateSmartCoverLetter(resumeForLetter, jobDescForLetter);
            }
        }
    }

    private AnalysisResponse parseAnalysisResponse(String aiResponse) {
        try {
            // Extract JSON from response (sometimes AI adds markdown formatting)
            String jsonStr = aiResponse.trim();
            if (jsonStr.startsWith("```json")) {
                jsonStr = jsonStr.substring(7);
            }
            if (jsonStr.startsWith("```")) {
                jsonStr = jsonStr.substring(3);
            }
            if (jsonStr.endsWith("```")) {
                jsonStr = jsonStr.substring(0, jsonStr.length() - 3);
            }
            jsonStr = jsonStr.trim();

            JsonNode root = objectMapper.readTree(jsonStr);

            int matchScore = root.path("matchScore").asInt(50);

            List<String> keywords = new ArrayList<>();
            root.path("missingKeywords").forEach(node -> keywords.add(node.asText()));

            List<String> suggestions = new ArrayList<>();
            root.path("suggestions").forEach(node -> suggestions.add(node.asText()));

            return new AnalysisResponse(
                    matchScore,
                    keywords.toArray(new String[0]),
                    suggestions.toArray(new String[0]));
        } catch (Exception e) {
            // Fallback response if parsing fails
            return new AnalysisResponse(
                    50,
                    new String[] { "Unable to parse AI response" },
                    new String[] { "Please try again or check your API key configuration" });
        }
    }

    public String rewriteResume(String resumeText, String jobDescription) {
        String prompt = String.format(
                "You are a professional resume writer. Rewrite the following resume text to better match the job description.\n"
                        +
                        "Rules:\n" +
                        "1. Improve grammar and clarity.\n" +
                        "2. Use active voice.\n" +
                        "3. Incorporate relevant keywords from the job description naturally.\n" +
                        "4. Quantify achievements where possible.\n" +
                        "5. Maintain the original structure but polish the content.\n\n" +
                        "Resume:\n%s\n\n" +
                        "Job Description:\n%s\n\n" +
                        "Respond with ONLY the rewritten resume text in Markdown format.",
                resumeText, jobDescription);

        try {
            return callGeminiAPI(prompt);
        } catch (Exception e) {
            System.err.println("GEMINI API ERROR (Rewrite): " + e.getMessage());
            System.out.println("Using Smart Mock AI for resume rewrite...");
            return smartMockAIService.generateSmartRewrite(resumeText, jobDescription);
        }
    }
}
