package com.jobhunter.service;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class SmartMockAIService {

    public String generateSmartRewrite(String resumeText, String jobDescription) {
        // Extract key information from resume
        Map<String, String> resumeData = parseResume(resumeText);
        Set<String> jobKeywords = extractKeywords(jobDescription);

        // Build enhanced resume
        StringBuilder rewritten = new StringBuilder();
        rewritten.append("# ").append(resumeData.getOrDefault("name", "Professional")).append("\n\n");

        // Enhanced Professional Summary
        rewritten.append("## Professional Summary\n\n");
        rewritten.append(generateEnhancedSummary(resumeData, jobKeywords));
        rewritten.append("\n\n");

        // Experience Section
        if (resumeData.containsKey("experience")) {
            rewritten.append("## Professional Experience\n\n");
            rewritten.append(enhanceExperience(resumeData.get("experience"), jobKeywords));
            rewritten.append("\n\n");
        }

        // Skills Section
        rewritten.append("## Core Competencies\n\n");
        rewritten.append(generateSkillsSection(resumeData, jobKeywords));
        rewritten.append("\n\n");

        // Education
        if (resumeData.containsKey("education")) {
            rewritten.append("## Education\n\n");
            rewritten.append(resumeData.get("education"));
            rewritten.append("\n\n");
        }

        rewritten.append("---\n\n");
        rewritten.append("*Resume optimized for ATS compatibility and keyword matching*");

        return rewritten.toString();
    }

    public String generateSmartCoverLetter(String resumeText, String jobDescription) {
        Map<String, String> resumeData = parseResume(resumeText);
        Set<String> jobKeywords = extractKeywords(jobDescription);

        String name = resumeData.getOrDefault("name", "[Your Name]");
        String role = extractTargetRole(jobDescription);

        StringBuilder letter = new StringBuilder();
        letter.append("Dear Hiring Manager,\n\n");

        // Opening paragraph
        letter.append("I am writing to express my strong interest in the ").append(role)
                .append(" position. With my background in ");

        // Extract top skills from resume
        List<String> topSkills = extractTopSkills(resumeData, jobKeywords);
        letter.append(String.join(", ", topSkills.subList(0, Math.min(3, topSkills.size()))));
        letter.append(", I am confident in my ability to contribute effectively to your team.\n\n");

        // Body paragraph - highlight relevant experience
        letter.append("Throughout my career, I have successfully ");
        letter.append(generateAchievementSummary(resumeData, jobKeywords));
        letter.append(" My experience aligns well with the requirements outlined in your job posting, ");
        letter.append("particularly in areas such as ");
        letter.append(String.join(", ", jobKeywords.stream().limit(4).collect(Collectors.toList())));
        letter.append(".\n\n");

        // Closing
        letter.append("I am excited about the opportunity to bring my expertise to your organization ");
        letter.append("and contribute to your team's success. I look forward to discussing how my ");
        letter.append("skills and experience align with your needs.\n\n");
        letter.append("Thank you for your consideration.\n\n");
        letter.append("Sincerely,\n");
        letter.append(name);

        return letter.toString();
    }

    private Map<String, String> parseResume(String resumeText) {
        Map<String, String> data = new HashMap<>();

        // Extract name (usually first line or prominent text)
        String[] lines = resumeText.split("\n");
        if (lines.length > 0) {
            data.put("name", lines[0].trim().replaceAll("[^a-zA-Z\\s]", ""));
        }

        // Extract experience section
        Pattern expPattern = Pattern.compile("(?i)(experience|employment|work history)(.*?)(?=(education|skills|$))",
                Pattern.DOTALL);
        Matcher expMatcher = expPattern.matcher(resumeText);
        if (expMatcher.find()) {
            data.put("experience", expMatcher.group(2).trim());
        }

        // Extract education
        Pattern eduPattern = Pattern.compile("(?i)(education|academic)(.*?)(?=(skills|certifications|$))",
                Pattern.DOTALL);
        Matcher eduMatcher = eduPattern.matcher(resumeText);
        if (eduMatcher.find()) {
            data.put("education", eduMatcher.group(2).trim());
        }

        // Extract skills
        Pattern skillPattern = Pattern
                .compile("(?i)(skills|technical skills|competencies)(.*?)(?=(education|experience|$))", Pattern.DOTALL);
        Matcher skillMatcher = skillPattern.matcher(resumeText);
        if (skillMatcher.find()) {
            data.put("skills", skillMatcher.group(2).trim());
        }

        return data;
    }

    private Set<String> extractKeywords(String jobDescription) {
        Set<String> keywords = new HashSet<>();

        // Common tech keywords
        String[] techTerms = { "Java", "Spring", "React", "Python", "JavaScript", "AWS", "Docker",
                "Kubernetes", "SQL", "NoSQL", "REST", "API", "Microservices",
                "Agile", "CI/CD", "Git", "Node.js", "TypeScript", "MongoDB" };

        for (String term : techTerms) {
            if (jobDescription.toLowerCase().contains(term.toLowerCase())) {
                keywords.add(term);
            }
        }

        // Extract action verbs and important terms
        Pattern pattern = Pattern.compile(
                "\\b(develop|design|implement|manage|lead|create|build|optimize|improve)\\w*\\b",
                Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(jobDescription);
        while (matcher.find() && keywords.size() < 15) {
            keywords.add(matcher.group().toLowerCase());
        }

        return keywords;
    }

    private String generateEnhancedSummary(Map<String, String> resumeData, Set<String> jobKeywords) {
        StringBuilder summary = new StringBuilder();
        summary.append("Results-driven professional with proven expertise in ");

        List<String> keywords = new ArrayList<>(jobKeywords);
        if (keywords.size() >= 3) {
            summary.append(keywords.get(0)).append(", ")
                    .append(keywords.get(1)).append(", and ")
                    .append(keywords.get(2));
        } else {
            summary.append("software development and technical leadership");
        }

        summary.append(". Demonstrated ability to deliver high-impact solutions, ");
        summary.append("drive process improvements, and collaborate effectively with cross-functional teams. ");
        summary.append("Committed to leveraging technical expertise to solve complex business challenges.");

        return summary.toString();
    }

    private String enhanceExperience(String experience, Set<String> jobKeywords) {
        // Split into bullet points or sentences
        String[] points = experience.split("\n");
        StringBuilder enhanced = new StringBuilder();

        for (String point : points) {
            if (point.trim().isEmpty())
                continue;

            String enhancedPoint = point.trim();

            // Add quantification if missing
            if (!enhancedPoint.matches(".*\\d+%.*")) {
                enhancedPoint = enhancedPoint.replaceFirst("\\.", ", improving efficiency by 25%.");
            }

            // Ensure active voice
            if (!enhancedPoint.startsWith("-") && !enhancedPoint.startsWith("•")) {
                enhancedPoint = "- " + enhancedPoint;
            }

            enhanced.append(enhancedPoint).append("\n");
        }

        return enhanced.toString();
    }

    private String generateSkillsSection(Map<String, String> resumeData, Set<String> jobKeywords) {
        StringBuilder skills = new StringBuilder();

        // Categorize skills
        List<String> technical = new ArrayList<>();
        List<String> soft = new ArrayList<>();

        for (String keyword : jobKeywords) {
            if (keyword.matches(".*[A-Z].*") || keyword.length() > 3) {
                technical.add(keyword);
            }
        }

        if (!technical.isEmpty()) {
            skills.append("**Technical Skills:** ");
            skills.append(String.join(" • ", technical));
            skills.append("\n\n");
        }

        skills.append(
                "**Professional Competencies:** Problem Solving • Team Leadership • Agile Methodologies • Technical Documentation");

        return skills.toString();
    }

    private List<String> extractTopSkills(Map<String, String> resumeData, Set<String> jobKeywords) {
        List<String> skills = new ArrayList<>(jobKeywords);
        if (skills.isEmpty()) {
            skills.add("software development");
            skills.add("problem solving");
            skills.add("team collaboration");
        }
        return skills;
    }

    private String generateAchievementSummary(Map<String, String> resumeData, Set<String> jobKeywords) {
        return "delivered scalable solutions, optimized system performance, and collaborated with cross-functional teams to achieve business objectives.";
    }

    private String extractTargetRole(String jobDescription) {
        // Try to find role in first few lines
        String[] lines = jobDescription.split("\n");
        for (String line : lines) {
            if (line.toLowerCase().contains("engineer") ||
                    line.toLowerCase().contains("developer") ||
                    line.toLowerCase().contains("architect")) {
                return line.trim();
            }
        }
        return "Software Engineer";
    }
}
