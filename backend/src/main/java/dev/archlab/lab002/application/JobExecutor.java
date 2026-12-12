package dev.archlab.lab002.application;

import org.springframework.stereotype.Service;

@Service
public class JobExecutor {

    private final JobTracker tracker;

    public JobExecutor(JobTracker tracker) {
        this.tracker = tracker;
    }

    public void run(Long jobId, Job job) {
        tracker.start(jobId);

        job.execute(jobId);

        tracker.complete(jobId);
    }
}
