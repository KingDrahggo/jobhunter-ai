package com.jobhunter.model;

public class CoverLetterResponse {
    private String text;

    public CoverLetterResponse() {
    }

    public CoverLetterResponse(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
