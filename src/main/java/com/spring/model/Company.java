package com.spring.model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "companies")
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String unofficialName;

    @Column(length = 2000)
    private String description;

    private String industryType;
    private String companySize;
    private String headquarters;
    private String websiteUrl;
    private Integer foundationYear;

    private String email;
    private String phone;
    private String linkedin;
    private String facebook;
    private String twitter;
    private String googleMapsEmbed;

    @Column(length = 2000)
    private String hiringProcess;

    @Column(length = 2000)
    private String benefits;

    @Column(length = 2000)
    private String culture;

    private Boolean verified;
    private String awards;
    private String careerPageLink;
    private String testimonials;

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUnofficialName() {
		return unofficialName;
	}

	public void setUnofficialName(String unofficialName) {
		this.unofficialName = unofficialName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getIndustryType() {
		return industryType;
	}

	public void setIndustryType(String industryType) {
		this.industryType = industryType;
	}

	public String getCompanySize() {
		return companySize;
	}

	public void setCompanySize(String companySize) {
		this.companySize = companySize;
	}

	public String getHeadquarters() {
		return headquarters;
	}

	public void setHeadquarters(String headquarters) {
		this.headquarters = headquarters;
	}

	public String getWebsiteUrl() {
		return websiteUrl;
	}

	public void setWebsiteUrl(String websiteUrl) {
		this.websiteUrl = websiteUrl;
	}

	public Integer getFoundationYear() {
		return foundationYear;
	}

	public void setFoundationYear(Integer foundationYear) {
		this.foundationYear = foundationYear;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getLinkedin() {
		return linkedin;
	}

	public void setLinkedin(String linkedin) {
		this.linkedin = linkedin;
	}

	public String getFacebook() {
		return facebook;
	}

	public void setFacebook(String facebook) {
		this.facebook = facebook;
	}

	public String getTwitter() {
		return twitter;
	}

	public void setTwitter(String twitter) {
		this.twitter = twitter;
	}

	public String getGoogleMapsEmbed() {
		return googleMapsEmbed;
	}

	public void setGoogleMapsEmbed(String googleMapsEmbed) {
		this.googleMapsEmbed = googleMapsEmbed;
	}

	public String getHiringProcess() {
		return hiringProcess;
	}

	public void setHiringProcess(String hiringProcess) {
		this.hiringProcess = hiringProcess;
	}

	public String getBenefits() {
		return benefits;
	}

	public void setBenefits(String benefits) {
		this.benefits = benefits;
	}

	public String getCulture() {
		return culture;
	}

	public void setCulture(String culture) {
		this.culture = culture;
	}

	public Boolean getVerified() {
		return verified;
	}

	public void setVerified(Boolean verified) {
		this.verified = verified;
	}

	public String getAwards() {
		return awards;
	}

	public void setAwards(String awards) {
		this.awards = awards;
	}

	public String getCareerPageLink() {
		return careerPageLink;
	}

	public void setCareerPageLink(String careerPageLink) {
		this.careerPageLink = careerPageLink;
	}

	public String getTestimonials() {
		return testimonials;
	}

	public void setTestimonials(String testimonials) {
		this.testimonials = testimonials;
	}

	public String getSeoUrl() {
		return seoUrl;
	}

	public void setSeoUrl(String seoUrl) {
		this.seoUrl = seoUrl;
	}

	public String getHrContact() {
		return hrContact;
	}

	public void setHrContact(String hrContact) {
		this.hrContact = hrContact;
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public Date getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}

	public double getTotalRating() {
		return totalRating;
	}

	public void setTotalRating(double totalRating) {
		this.totalRating = totalRating;
	}

	public int getTotalVotes() {
		return totalVotes;
	}

	public void setTotalVotes(int totalVotes) {
		this.totalVotes = totalVotes;
	}

	public String getOwnerEmail() {
		return ownerEmail;
	}

	public void setOwnerEmail(String ownerEmail) {
		this.ownerEmail = ownerEmail;
	}

	private String seoUrl;
    private String hrContact;

    private Date createdAt = new Date();
    private Date updatedAt = new Date();

    private double totalRating = 0; // average rating
    private int totalVotes = 0;     // number of votes

    private String ownerEmail; // owner email for access control

    // Getters and Setters
}
