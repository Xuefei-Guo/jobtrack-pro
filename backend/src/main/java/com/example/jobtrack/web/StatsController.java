package com.example.jobtrack.web;

import com.example.jobtrack.data.entity.JobApplication.Status;
import com.example.jobtrack.data.repo.JobApplicationRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/stats")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class StatsController {
  private final JobApplicationRepository repo;
  public StatsController(JobApplicationRepository r){ this.repo = r; }

  @GetMapping("/status")
  public Map<String, Long> status(){
    Map<String, Long> m = new LinkedHashMap<>();
    for(var s: Status.values()) m.put(s.name(), repo.countByStatus(s));
    return m;
  }
}
