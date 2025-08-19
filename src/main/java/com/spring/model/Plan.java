package com.spring.model;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "plans")
public class Plan {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;          // e.g. "Monthly Plan"
    private String description;   // e.g. "30 Days Access"
    private Double price;         // e.g. 199.0
    private Integer durationDays; // e.g. 30 (duration of plan in days)

    @ElementCollection
    private List<String> features; // list of feature descriptions

    // Constructors, getters and setters
    public Plan() {}

    public Plan(String name, String description, Double price, Integer durationDays, List<String> features) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.durationDays = durationDays;
        this.features = features;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Integer getDurationDays() {
		return durationDays;
	}

	public void setDurationDays(Integer durationDays) {
		this.durationDays = durationDays;
	}

	public List<String> getFeatures() {
		return features;
	}

	public void setFeatures(List<String> features) {
		this.features = features;
	}

    // Getters and setters here...
}