package com.example.jobtrack.web.dto;

import jakarta.validation.constraints.*;

public record JobDto(
    Long id,
    @NotBlank(message = "Company name cannot be empty")
    @Size(max = 100, message = "Company name cannot exceed 100 characters")
    String company,
    
    @NotBlank(message = "Job title cannot be empty") 
    @Size(max = 100, message = "Job title cannot exceed 100 characters")
    String title,
    
    @Size(max = 100, message = "Work location cannot exceed 100 characters")
    String location,
    
    @Size(max = 100, message = "Information source cannot exceed 100 characters")
    String source,
    
    String appliedDate,
    String status,
    
    @Min(value = 0, message = "Minimum salary cannot be negative")
    Integer salaryMin,
    
    @Min(value = 0, message = "Maximum salary cannot be negative")
    Integer salaryMax,
    
    String jobLink,
    
    @Size(max = 2000, message = "Notes cannot exceed 2000 characters")
    String notes
) {}