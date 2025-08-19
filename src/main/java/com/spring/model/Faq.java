package com.spring.model;

import javax.persistence.*;

@Entity
@Table(name = "faq")
public class Faq {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String question;
    private String answer;
    private String category;    // e.g. "Account", "Job Management"
    private String roleType;    // "Company" or "Jobseeker"
    private int views;

    // Constructors
    public Faq() {}

    public Faq(Long id, String question, String answer, String category, String roleType, int views) {
        this.id = id;
        this.question = question;
        this.answer = answer;
        this.category = category;
        this.roleType = roleType;
        this.views = views;
    }

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getQuestion() {
		return question;
	}

	public void setQuestion(String question) {
		this.question = question;
	}

	public String getAnswer() {
		return answer;
	}

	public void setAnswer(String answer) {
		this.answer = answer;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getRoleType() {
		return roleType;
	}

	public void setRoleType(String roleType) {
		this.roleType = roleType;
	}

	public int getViews() {
		return views;
	}

	public void setViews(int views) {
		this.views = views;
	}

	

    // Getters & Setters
    // ... [generate all fields]
}