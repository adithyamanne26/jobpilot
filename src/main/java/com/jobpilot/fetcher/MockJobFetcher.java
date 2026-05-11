package com.jobpilot.fetcher;

import com.jobpilot.model.Job;

import java.util.List;

public class MockJobFetcher extends BaseJobFetcher{

    public MockJobFetcher() {
        setSourceName("Mock");
    }

    @Override
    public List<Job> fetchJobs() {
        super.fetchJobs();

        Job job1 = new Job();
        job1.setTitle("Software Engineer");
        job1.setCompany("Amazon");
        job1.setSalary(100.00);
        job1.setLocation("Seattle");
        job1.setDescription("Onsite role");

        Job job2 = new Job();
        job2.setTitle("Data Engineer");
        job2.setCompany("Meta");
        job2.setSalary(150.00);
        job2.setLocation("Bay Area");
        job2.setDescription("Hybrid role");

        return List.of(job1,job2);
    }
}
