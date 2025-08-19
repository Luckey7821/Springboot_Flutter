package com.spring.dto;

public class JobDTO {
    private Long id;
    private String title;
    private String description;
    private String category;
    private String jobType;
//    private Long companyId;
//
//    public Long getCompanyId() {
//		return companyId;
//	}
//
//	public void setCompanyId(Long companyId) {
//		this.companyId = companyId;
//	}

	public JobDTO(Long id, String title, String description, String category, String jobType) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.jobType = jobType;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getJobType() { return jobType; }
    public void setJobType(String jobType) { this.jobType = jobType; }
}
