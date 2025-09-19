package com.example.jobtrack.data.repo;

import com.example.jobtrack.data.entity.JobApplication;
import com.example.jobtrack.data.entity.JobApplication.Status;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import java.time.*;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
  @Query("select j from JobApplication j where (:kw is null or lower(j.company) like lower(concat('%',:kw,'%')) or lower(j.title) like lower(concat('%',:kw,'%')))")
  Page<JobApplication> search(String kw, Pageable pageable);
  long countByStatus(Status status);
  Page<JobApplication> findByAppliedDateBetween(LocalDate s, LocalDate e, Pageable pageable);
}
