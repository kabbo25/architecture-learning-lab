package dev.archlab.lab002.presentation;

import dev.archlab.lab002.domain.BackgroundJob;

public record JobResponse(Long jobId, String type, String status) {

    public static JobResponse from(BackgroundJob job) {
        return new JobResponse(job.getJobId(), job.getType(), job.getStatus());
    }
}
