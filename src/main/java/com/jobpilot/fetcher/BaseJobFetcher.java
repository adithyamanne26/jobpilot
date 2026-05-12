package com.jobpilot.fetcher;

import com.jobpilot.model.Job;

import java.util.List;

public abstract class BaseJobFetcher implements JobFetcher{
    private String sourceName;
    public String getSourceName() {
        return sourceName;
    }

    public void setSourceName(String sourceName) {
        this.sourceName = sourceName;
    }
    public abstract List<Job> fetchJobs();

    public void printSource(){
        System.out.println("Source: "+sourceName);
    }

}
