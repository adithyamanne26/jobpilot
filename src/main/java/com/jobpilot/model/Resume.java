package com.jobpilot.model;

import java.util.List;

public class Resume {

    private String fileName;
    private String filePath;
    private String extractedText;
    private List<String> skills;

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        String lowerCaseFileName = fileName.toLowerCase();
        if(lowerCaseFileName.endsWith(".pdf") || lowerCaseFileName.endsWith(".docx")) {
            this.fileName = fileName;
        }else {
            System.out.println("Invalid file format");
        }
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getExtractedText() {
        return extractedText;
    }

    public void setExtractedText(String extractedText) {
        this.extractedText = extractedText;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        if(skills != null && !skills.isEmpty()){
            this.skills = skills;
        }else{
            System.out.println("Skills can't be empty");
        }
    }


}
