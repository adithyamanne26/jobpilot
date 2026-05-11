package com.jobpilot;

import com.jobpilot.fetcher.AdzunaFetcher;
import com.jobpilot.fetcher.BaseJobFetcher;
import com.jobpilot.fetcher.MockJobFetcher;
import com.jobpilot.model.Job;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        AdzunaFetcher af = new AdzunaFetcher();
        MockJobFetcher mf = new MockJobFetcher();
        List<BaseJobFetcher> jobFetchers = new ArrayList<>();
        jobFetchers.add(af);
        jobFetchers.add(mf);

        for(BaseJobFetcher fetchers: jobFetchers){
            fetchers.printSource();
            List<Job> count = fetchers.fetchJobs();
            System.out.println("Jobs fetched :"+count.size());
        }
    }
}
