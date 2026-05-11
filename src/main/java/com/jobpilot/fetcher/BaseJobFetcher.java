package com.jobpilot.fetcher;

import com.jobpilot.model.Job;

import java.util.ArrayList;
import java.util.List;

public class BaseJobFetcher {
    private String sourceName;
    public String getSourceName() {
        return sourceName;
    }

    public void setSourceName(String sourceName) {
        this.sourceName = sourceName;
    }
    public List<Job> fetchJobs(){
        System.out.println("Fetching jobs from: "+sourceName);
        return new ArrayList<>();
    }
    public void printSource(){
        System.out.println("Source: "+sourceName);
    }

}
