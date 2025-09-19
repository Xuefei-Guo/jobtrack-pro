package com.example.jobtrack.web;

import com.example.jobtrack.service.JobService;
import com.example.jobtrack.util.PageResponse;
import com.example.jobtrack.web.dto.JobDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Page;
import jakarta.validation.Valid;
import java.time.LocalDate;

/**
 * Job Application REST Controller
 * 
 * This controller handles all HTTP requests related to job applications.
 * It provides RESTful endpoints for CRUD operations, search functionality,
 * and date range filtering. All responses are wrapped in appropriate HTTP status codes.
 */
@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class JobController {
    
    private static final Logger log = LoggerFactory.getLogger(JobController.class);
    private final JobService jobService;
    
    /**
     * Constructor for dependency injection
     * 
     * @param jobService The job service for business logic operations
     */
    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    /**
     * Get paginated list of job applications with optional keyword search
     * 
     * @param kw Optional keyword for searching (company name, job title, etc.)
     * @param page Page number for pagination (0-based, default: 0)
     * @param size Number of items per page (default: 10)
     * @return Paginated response containing job applications and metadata
     */
    @GetMapping
    public ResponseEntity<PageResponse<JobDto>> list(
            @RequestParam(required = false) String kw,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        log.debug("Received job application list request: kw={}, page={}, size={}", kw, page, size);
        Page<JobDto> result = jobService.searchJobs(kw, page, size);
        PageResponse<JobDto> response = new PageResponse<>(
            result.getContent(), 
            page, 
            size, 
            result.getTotalElements(), 
            result.getTotalPages()
        );
        log.debug("Returning job application list: total={}", result.getTotalElements());
        return ResponseEntity.ok(response);
    }

    /**
     * Get job applications within a specific date range
     * 
     * @param start Start date in ISO format (YYYY-MM-DD)
     * @param end End date in ISO format (YYYY-MM-DD)
     * @param page Page number for pagination (0-based, default: 0)
     * @param size Number of items per page (default: 10)
     * @return Paginated response containing job applications within the date range
     */
    @GetMapping("/range")
    public ResponseEntity<PageResponse<JobDto>> range(
            @RequestParam String start, 
            @RequestParam String end,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        LocalDate startDate = LocalDate.parse(start);
        LocalDate endDate = LocalDate.parse(end);
        
        Page<JobDto> result = jobService.findJobsBetweenDates(startDate, endDate, page, size);
        PageResponse<JobDto> response = new PageResponse<>(
            result.getContent(), 
            page, 
            size, 
            result.getTotalElements(), 
            result.getTotalPages()
        );
        return ResponseEntity.ok(response);
    }

    /**
     * Create a new job application
     * 
     * @param jobDto The job application data (validated)
     * @return The created job application with assigned ID and timestamps
     */
    @PostMapping
    public ResponseEntity<JobDto> create(@Valid @RequestBody JobDto jobDto) {
        JobDto created = jobService.createJob(jobDto);
        return ResponseEntity.ok(created);
    }

    /**
     * Update an existing job application
     * 
     * @param id The ID of the job application to update
     * @param jobDto The updated job application data (validated)
     * @return The updated job application
     */
    @PutMapping("/{id}")
    public ResponseEntity<JobDto> update(
            @PathVariable Long id, 
            @Valid @RequestBody JobDto jobDto) {
        JobDto updated = jobService.updateJob(id, jobDto);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete a job application
     * 
     * @param id The ID of the job application to delete
     * @return Empty response with 204 No Content status
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        jobService.deleteJob(id);
        return ResponseEntity.noContent().build();
    }
}
