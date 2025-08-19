package com.spring.model;

import java.time.LocalDateTime;

public class PremiumFeature {
    private Long id;
    private String userEmail;      // user er email or userId jekhane premium apply korbe
    private String featureName;    // e.g. "CV Boosting", "Job Insights"
    private LocalDateTime startDate;   // premium subscription start time
    private LocalDateTime endDate;     // premium subscription end time
    private boolean active;

    // constructors, getters, setters

    public PremiumFeature() {}

    public PremiumFeature(String userEmail, String featureName, LocalDateTime startDate, LocalDateTime endDate, boolean active) {
        this.userEmail = userEmail;
        this.featureName = featureName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.active = active;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public String getFeatureName() {
		return featureName;
	}

	public void setFeatureName(String featureName) {
		this.featureName = featureName;
	}

	public LocalDateTime getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDateTime startDate) {
		this.startDate = startDate;
	}

	public LocalDateTime getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDateTime endDate) {
		this.endDate = endDate;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

    // Getters and setters below
    // ...
}