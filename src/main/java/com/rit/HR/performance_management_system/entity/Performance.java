package com.rit.HR.performance_management_system.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity(name="Performance")
public class Performance extends BaseEntity{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	int id;
	String reviewMonth;
	int rating;
	String comments;
	Boolean promotionEligible;
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getReviewMonth() {
		return reviewMonth;
	}

	public void setReviewMonth(String reviewMonth) {
		this.reviewMonth = reviewMonth;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Boolean getPromotionEligible() {
		return promotionEligible;
	}

	public void setPromotionEligible(Boolean promotionEligible) {
		this.promotionEligible = promotionEligible;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	@ManyToOne
	Employee employee;

}
