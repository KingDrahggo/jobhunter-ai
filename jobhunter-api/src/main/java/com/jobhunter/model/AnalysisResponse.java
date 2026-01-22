package com.jobhunter.model;

public class AnalysisResponse {
    private int matchScore;
    private String[] missingKeywords;
    private String[] suggestions;

    public AnalysisResponse() {
    }

    public AnalysisResponse(int matchScore, String[] missingKeywords, String[] suggestions) {
        this.matchScore = matchScore;
        this.missingKeywords = missingKeywords;
        this.suggestions = suggestions;
    }

    public int getMatchScore() {
        return matchScore;
    }

    public void setMatchScore(int matchScore) {
        this.matchScore = matchScore;
    }

    public String[] getMissingKeywords() {
        return missingKeywords;
    }

    public void setMissingKeywords(String[] missingKeywords) {
        this.missingKeywords = missingKeywords;
    }

    public String[] getSuggestions() {
        return suggestions;
    }

    public void setSuggestions(String[] suggestions) {
        this.suggestions = suggestions;
    }
}
