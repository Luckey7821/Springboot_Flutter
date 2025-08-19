package com.spring.dto;

import java.time.LocalDateTime;

public class JobApplicationResponse {
	
	
	private String jobTitle;
    private String companyName;
    private LocalDateTime appliedAt;
    private String status;

    public JobApplicationResponse(String jobTitle, String companyName, LocalDateTime appliedAt, String status) {
        this.jobTitle = jobTitle;
        this.companyName = companyName;
        this.appliedAt = appliedAt;
        this.status = status;
    }
	//add new
	 private Long id;
	    private JobDTO job;
	    private String resumeFilePath;
	    private Long companyId; // ✅ add this
	
	
    public Long getCompanyId() {
			return companyId;
		}

		public void setCompanyId(Long companyId) {
			this.companyId = companyId;
		}

	public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public JobDTO getJob() {
			return job;
		}

		public void setJob(JobDTO job) {
			this.job = job;
		}

		public String getResumeFilePath() {
			return resumeFilePath;
		}

		public void setResumeFilePath(String resumeFilePath) {
			this.resumeFilePath = resumeFilePath;
		}
		
		
		public JobApplicationResponse(
			    Long id,
			    JobDTO job,
			    String resumeFilePath,
			    Long companyId,
			    String jobTitle,
			    String companyName,
			    LocalDateTime appliedAt,
			    String status
			) {
			    this.id = id;
			    this.job = job;
			    this.resumeFilePath = resumeFilePath;
			    this.companyId = companyId;
			    this.jobTitle = jobTitle;
			    this.companyName = companyName;
			    this.appliedAt = appliedAt;
			    this.status = status;
			}

	

    // Getters and setters
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public LocalDateTime getAppliedAt() { return appliedAt; }
    public void setAppliedAt(LocalDateTime appliedAt) { this.appliedAt = appliedAt; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
