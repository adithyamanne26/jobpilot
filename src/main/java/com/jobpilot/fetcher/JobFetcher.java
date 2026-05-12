package com.jobpilot.fetcher;

import com.jobpilot.model.Job;

import java.util.List;

public interface JobFetcher {
    List<Job> fetchJobs();
    void printSource();
}
