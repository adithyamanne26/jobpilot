package com.jobpilot;

import com.jobpilot.model.Job;
import com.jobpilot.model.Resume;
import com.jobpilot.model.User;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        Job job = new Job();
        Resume resume = new Resume();
        User user = new User();

        job.setTitle("Software Engineer");
        job.setCompany("Google");
        job.setLocation("California");
        job.setSalary(100.00);
        job.setDescription("Experienced software engineer with Java");

        resume.setFileName("resume.pdf");
        resume.setFilePath("downloads/resume.pdf");
        resume.setSkills(List.of("Java","SpringBoot","SQL"));
        resume.setExtractedText("Summary");

        user.setEmail("manne@email.com");
        user.setName("Adithya");
        user.setPassword("12345678");
        user.setPhone("1234578957");

        System.out.println("Job: " + job.getTitle() + " at " + job.getCompany()
                + " | " + job.getLocation()
                + " | $" + job.getSalary());
        System.out.println("User: "+user.getName()
                + " | " +user.getEmail()
                + " | " +user.getPhone());
        System.out.println("Resume: "+resume.getFileName()
                + " | " +resume.getFilePath()
                + " | " +resume.getExtractedText()
                + " | " +resume.getSkills());
    }
}
