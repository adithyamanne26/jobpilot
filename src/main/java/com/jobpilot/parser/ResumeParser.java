package com.jobpilot.parser;

import com.jobpilot.model.Resume;

import java.util.List;

public interface ResumeParser {
    Resume parse(String filePath);
    List<String> extractSkills(String text);
}
