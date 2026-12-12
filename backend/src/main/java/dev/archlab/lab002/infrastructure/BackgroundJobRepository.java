package dev.archlab.lab002.infrastructure;

import dev.archlab.lab002.domain.BackgroundJob;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface BackgroundJobRepository extends JpaRepository<BackgroundJob, Long> {

    List<BackgroundJob> findAllByOrderByJobIdAsc();

    @Transactional
    @Modifying
    @Query("update BackgroundJob j set j.status = 'PENDING' where j.jobId = :jobId")
    void resetStatus(@Param("jobId") Long jobId);
}
