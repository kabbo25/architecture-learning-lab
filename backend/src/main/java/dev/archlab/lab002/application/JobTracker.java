package dev.archlab.lab002.application;

import dev.archlab.lab002.infrastructure.BackgroundJobRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class JobTracker {

    private final BackgroundJobRepository repository;

    public JobTracker(BackgroundJobRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void start(Long jobId) {
        repository.findById(jobId).orElseThrow().setStatus("RUNNING");
    }

    @Transactional
    public void complete(Long jobId) {
        repository.findById(jobId).orElseThrow().setStatus("COMPLETED");
    }
}
