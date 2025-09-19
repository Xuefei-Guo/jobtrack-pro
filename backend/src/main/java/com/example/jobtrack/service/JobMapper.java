package com.example.jobtrack.service;

import com.example.jobtrack.data.entity.JobApplication;
import com.example.jobtrack.web.dto.JobDto;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class JobMapper {
    
    public JobDto toDto(JobApplication entity) {
        if (entity == null) {
            return null;
        }
        
        return new JobDto(
            entity.id,
            entity.company,
            entity.title,
            entity.location,
            entity.source,
            entity.appliedDate != null ? entity.appliedDate.toString() : null,
            entity.status != null ? entity.status.name() : null,
            entity.salaryMin,
            entity.salaryMax,
            entity.jobLink,
            entity.notes
        );
    }
    
    public JobApplication toEntity(JobDto dto) {
        if (dto == null) {
            return null;
        }
        
        JobApplication entity = new JobApplication();
        entity.id = dto.id();
        entity.company = dto.company();
        entity.title = dto.title();
        entity.location = dto.location();
        entity.source = dto.source();
        entity.appliedDate = dto.appliedDate() != null ? 
            LocalDate.parse(dto.appliedDate()) : LocalDate.now();
        entity.status = dto.status() != null ? 
            JobApplication.Status.valueOf(dto.status()) : JobApplication.Status.PREP;
        entity.salaryMin = dto.salaryMin();
        entity.salaryMax = dto.salaryMax();
        entity.jobLink = dto.jobLink();
        entity.notes = dto.notes();
        
        return entity;
    }
    
    public void updateEntity(JobApplication entity, JobDto dto) {
        if (entity == null || dto == null) {
            return;
        }
        
        if (dto.company() != null) entity.company = dto.company();
        if (dto.title() != null) entity.title = dto.title();
        entity.location = dto.location();
        entity.source = dto.source();
        if (dto.appliedDate() != null) {
            entity.appliedDate = LocalDate.parse(dto.appliedDate());
        }
        if (dto.status() != null) {
            entity.status = JobApplication.Status.valueOf(dto.status());
        }
        entity.salaryMin = dto.salaryMin();
        entity.salaryMax = dto.salaryMax();
        entity.jobLink = dto.jobLink();
        entity.notes = dto.notes();
    }
}