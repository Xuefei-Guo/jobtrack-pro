package com.example.jobtrack.data.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.*;

/**
 * Job Application Entity
 * 
 * This entity represents a job application record containing all relevant information
 * about a job opportunity that a user has applied for or is planning to apply for.
 * It includes company details, position information, application status, and audit fields.
 */
@Entity
@Table(name = "job_applications", 
       indexes = {
           @Index(name = "idx_company", columnList = "company"),
           @Index(name = "idx_applied_date", columnList = "appliedDate"),
           @Index(name = "idx_status", columnList = "status"),
           @Index(name = "idx_company_status", columnList = "company, status"),
           @Index(name = "idx_applied_date_status", columnList = "appliedDate, status")
       },
       uniqueConstraints = {
           @UniqueConstraint(name = "uk_company_title", 
                           columnNames = {"company", "title", "appliedDate"})
       })
public class JobApplication {
  
  /**
   * Unique identifier for the job application record
   */
  @Id 
  @GeneratedValue(strategy = GenerationType.IDENTITY) 
  public Long id;
  
  /**
   * Company name where the job is located
   * Required field with maximum length of 100 characters
   */
  @NotBlank(message = "Company name is required")
  @Size(max = 100, message = "Company name cannot exceed 100 characters")
  @Column(nullable = false, length = 100)
  public String company;
  
  /**
   * Job position title or role name
   * Required field with maximum length of 100 characters
   */
  @NotBlank(message = "Job title is required")
  @Size(max = 100, message = "Job title cannot exceed 100 characters")
  @Column(nullable = false, length = 100)
  public String title;
  
  /**
   * Work location (city, state, country, or remote)
   * Optional field with maximum length of 100 characters
   */
  @Size(max = 100, message = "Location cannot exceed 100 characters")
  @Column(length = 100)
  public String location;
  
  /**
   * Source where the job was found (e.g., LinkedIn, Indeed, company website)
   * Optional field with maximum length of 100 characters
   */
  @Size(max = 100, message = "Source cannot exceed 100 characters")
  @Column(length = 100)
  public String source;
  
  /**
   * Date when the application was submitted or planned to be submitted
   * Cannot be a future date, defaults to current date
   */
  @PastOrPresent(message = "Application date cannot be in the future")
  @Column(nullable = false)
  public LocalDate appliedDate = LocalDate.now();
  
  /**
   * Current status of the job application
   * Uses enum to ensure data integrity
   */
  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  public Status status = Status.PREP;
  
  /**
   * Minimum salary range for the position
   * Must be non-negative and not exceed 999,999
   */
  @Min(value = 0, message = "Minimum salary cannot be negative")
  @Max(value = 999999, message = "Minimum salary cannot exceed 999,999")
  public Integer salaryMin;
  
  /**
   * Maximum salary range for the position
   * Must be non-negative and not exceed 999,999
   */
  @Min(value = 0, message = "Maximum salary cannot be negative")
  @Max(value = 999999, message = "Maximum salary cannot exceed 999,999")
  public Integer salaryMax;
  
  /**
   * URL link to the job posting
   * Must be a valid URL format if provided
   */
  @Size(max = 500, message = "Job link cannot exceed 500 characters")
  @Pattern(regexp = "^(https?://)?[\\w.-]+\\.[a-zA-Z]{2,}(/.*)?$|^$", 
           message = "Please enter a valid URL")
  @Column(length = 500)
  public String jobLink;
  
  /**
   * Additional notes or comments about the job application
   * Optional field with maximum length of 2000 characters
   */
  @Size(max = 2000, message = "Notes cannot exceed 2000 characters")
  @Column(length = 2000)
  public String notes;
  
  /**
   * Timestamp when the record was created
   * Automatically set by Hibernate on entity creation
   */
  @CreationTimestamp
  @Column(name = "created_at", nullable = false, updatable = false)
  public LocalDateTime createdAt;
  
  /**
   * Timestamp when the record was last updated
   * Automatically updated by Hibernate on entity modification
   */
  @UpdateTimestamp
  @Column(name = "updated_at", nullable = false)
  public LocalDateTime updatedAt;
  
  /**
   * Custom validation to ensure salary range is logically correct
   * Maximum salary must be greater than or equal to minimum salary
   * 
   * @return true if salary range is valid or if either value is null
   */
  @AssertTrue(message = "Maximum salary must be greater than or equal to minimum salary")
  public boolean isSalaryRangeValid() {
    if (salaryMin == null || salaryMax == null) {
      return true; // Skip validation if either value is null
    }
    return salaryMax >= salaryMin;
  }

  /**
   * Job Application Status Enum
   * 
   * Represents the different stages of a job application process.
   * Each status has a display name for user interface presentation.
   */
  public enum Status { 
    /**
     * Preparing to apply - Job identified but application not yet submitted
     */
    PREP("Preparing"), 
    
    /**
     * Application submitted - Job application has been sent to the company
     */
    APPLIED("Applied"), 
    
    /**
     * Interview process - Currently in the interview stage
     */
    INTERVIEW("Interviewing"), 
    
    /**
     * Offer received - Company has extended a job offer
     */
    OFFER("Offer Received"), 
    
    /**
     * Application rejected - Company has declined the application
     */
    REJECTED("Rejected");
    
    /**
     * Human-readable display name for the status
     */
    private final String displayName;
    
    /**
     * Constructor for Status enum
     * 
     * @param displayName The user-friendly name for this status
     */
    Status(String displayName) {
      this.displayName = displayName;
    }
    
    /**
     * Get the display name for this status
     * 
     * @return The human-readable status name
     */
    public String getDisplayName() {
      return displayName;
    }
  }
}
