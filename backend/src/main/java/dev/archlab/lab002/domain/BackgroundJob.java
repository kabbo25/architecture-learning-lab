package dev.archlab.lab002.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "lab002_background_job")
public class BackgroundJob {

    @Id
    @Column(name = "job_id")
    private Long jobId;

    @Column(name = "type", nullable = false)
    private String type;

    @Column(name = "status", nullable = false)
    private String status;

    protected BackgroundJob() {
    }

    public Long getJobId() {
        return jobId;
    }

    public String getType() {
        return type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
