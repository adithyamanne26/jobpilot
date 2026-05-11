package com.jobpilot.fetcher;

import com.jobpilot.model.Job;

import java.util.ArrayList;
import java.util.List;

public class AdzunaFetcher extends BaseJobFetcher{
    public AdzunaFetcher() {
        setSourceName("Adzuna");
    }

    @Override
    public List<Job> fetchJobs() {
        super.fetchJobs();

        System.out.println("Connecting to Adzuna API...");
        return new ArrayList<>();
    }

    @Override
    public void printSource() {
        System.out.println("Source: Adzuna | Real-time job listings");
    }
}
