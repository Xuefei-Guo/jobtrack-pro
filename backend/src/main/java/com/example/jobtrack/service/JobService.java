package com.example.jobtrack.service;

import com.example.jobtrack.data.entity.JobApplication;
import com.example.jobtrack.data.repo.JobApplicationRepository;
import com.example.jobtrack.web.dto.JobDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;

/**
 * Job Service Layer
 * 
 * This service class handles all business logic related to job applications.
 * It provides methods for CRUD operations, search functionality, and data validation.
 * All database operations are wrapped in transactions for data consistency.
 */
@Service
@Transactional
public class JobService {
    
    private static final Logger log = LoggerFactory.getLogger(JobService.class);
    
    private final JobApplicationRepository repository;
    private final JobMapper mapper;
    
    /**
     * Constructor for dependency injection
     * 
     * @param repository The job application repository for data access
     * @param mapper The mapper for converting between entities and DTOs
     */
    public JobService(JobApplicationRepository repository, JobMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }
    
    /**
     * Search for job applications with optional keyword filtering
     * 
     * @param keyword Optional search keyword to filter results
     * @param page Page number for pagination (0-based)
     * @param size Number of items per page
     * @return Paginated list of job DTOs matching the search criteria
     */
    @Transactional(readOnly = true)
    public Page<JobDto> searchJobs(String keyword, int page, int size) {
        log.debug("Searching job applications: keyword={}, page={}, size={}", keyword, page, size);
        Pageable pageable = PageRequest.of(page, size, Sort.by("appliedDate").descending());
        Page<JobApplication> entityPage = repository.search(keyword, pageable);
        log.debug("Found {} job applications", entityPage.getTotalElements());
        return entityPage.map(mapper::toDto);
    }
    
    /**
     * Find job applications within a specific date range
     * 
     * @param startDate Start date of the range (inclusive)
     * @param endDate End date of the range (inclusive)
     * @param page Page number for pagination (0-based)
     * @param size Number of items per page
     * @return Paginated list of job DTOs within the specified date range
     */
    @Transactional(readOnly = true)
    public Page<JobDto> findJobsBetweenDates(LocalDate startDate, LocalDate endDate, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<JobApplication> entityPage = repository.findByAppliedDateBetween(startDate, endDate, pageable);
        return entityPage.map(mapper::toDto);
    }
    
    /**
     * Create a new job application record
     * 
     * @param jobDto The job data transfer object containing application details
     * @return The created job DTO with assigned ID and timestamps
     * @throws IllegalArgumentException if salary range validation fails
     */
    public JobDto createJob(JobDto jobDto) {
        log.info("Creating new job application: company={}, title={}", jobDto.company(), jobDto.title());
        // Validate salary range before creating
        validateSalaryRange(jobDto);
        
        JobApplication entity = mapper.toEntity(jobDto);
        JobApplication saved = repository.save(entity);
        log.info("Successfully created job application with ID={}", saved.id);
        return mapper.toDto(saved);
    }
    
    /**
     * Update an existing job application record
     * 
     * @param id The ID of the job application to update
     * @param jobDto The updated job data
     * @return The updated job DTO
     * @throws IllegalArgumentException if job not found or salary range validation fails
     */
    public JobDto updateJob(Long id, JobDto jobDto) {
        log.info("Updating job application: ID={}, company={}, title={}", id, jobDto.company(), jobDto.title());
        // Validate salary range before updating
        validateSalaryRange(jobDto);
        
        JobApplication entity = repository.findById(id)
            .orElseThrow(() -> {
                log.warn("Attempted to update non-existent job application: ID={}", id);
                return new IllegalArgumentException("Job not found with id: " + id);
            });
        
        mapper.updateEntity(entity, jobDto);
        JobApplication updated = repository.save(entity);
        log.info("Successfully updated job application: ID={}", id);
        return mapper.toDto(updated);
    }
    
    /**
     * Delete a job application record
     * 
     * @param id The ID of the job application to delete
     * @throws IllegalArgumentException if job not found
     */
    public void deleteJob(Long id) {
        log.info("Deleting job application: ID={}", id);
        if (!repository.existsById(id)) {
            log.warn("Attempted to delete non-existent job application: ID={}", id);
            throw new IllegalArgumentException("Job not found with id: " + id);
        }
        repository.deleteById(id);
        log.info("Successfully deleted job application: ID={}", id);
    }
    
    /**
     * Validate that the salary range is logically correct
     * 
     * @param jobDto The job DTO to validate
     * @throws IllegalArgumentException if maximum salary is less than minimum salary
     */
    private void validateSalaryRange(JobDto jobDto) {
        Integer salaryMin = jobDto.salaryMin();
        Integer salaryMax = jobDto.salaryMax();
        
        if (salaryMin != null && salaryMax != null && salaryMin > salaryMax) {
            throw new IllegalArgumentException("Maximum salary cannot be less than minimum salary");
        }
    }
}
