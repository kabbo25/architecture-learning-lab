package dev.archlab.lab002.presentation;

import dev.archlab.lab002.application.EmailJob;
import dev.archlab.lab002.application.InvoiceJob;
import dev.archlab.lab002.application.JobExecutor;
import dev.archlab.lab002.domain.BackgroundJob;
import dev.archlab.lab002.infrastructure.BackgroundJobRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/lab-002/jobs")
public class JobController {

    private final BackgroundJobRepository repository;
    private final EmailJob emailJob;
    private final InvoiceJob invoiceJob;
    private final JobExecutor jobExecutor;

    public JobController(BackgroundJobRepository repository, EmailJob emailJob, InvoiceJob invoiceJob,
                         JobExecutor jobExecutor) {
        this.repository = repository;
        this.emailJob = emailJob;
        this.invoiceJob = invoiceJob;
        this.jobExecutor = jobExecutor;
    }

    @GetMapping
    public List<JobResponse> listJobs() {
        return repository.findAllByOrderByJobIdAsc().stream().map(JobResponse::from).toList();
    }

    @PostMapping("/{jobId}/execute")
    public JobResponse execute(@PathVariable Long jobId) {
        BackgroundJob job = repository.findById(jobId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        switch (job.getType()) {
            case "EMAIL" -> jobExecutor.run(jobId, emailJob);
            case "INVOICE" -> jobExecutor.run(jobId, invoiceJob);
            default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        return JobResponse.from(repository.findById(jobId).orElseThrow());
    }

    @PostMapping("/{jobId}/execute-direct")
    public JobResponse executeDirect(@PathVariable Long jobId) {
        BackgroundJob job = repository.findById(jobId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        switch (job.getType()) {
            case "EMAIL" -> emailJob.execute(jobId);
            case "INVOICE" -> invoiceJob.execute(jobId);
            default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        return JobResponse.from(repository.findById(jobId).orElseThrow());
    }

    @PostMapping("/{jobId}/reset")
    public JobResponse reset(@PathVariable Long jobId) {
        repository.findById(jobId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        repository.resetStatus(jobId);
        return JobResponse.from(repository.findById(jobId).orElseThrow());
    }
}
