package com.rit.HR.performance_management_system.dto;

public class PerformanceRequestDTO {
	
	Long employeeId;
	String reviewMonth;
	Integer rating;
	String comments;
	
	
	
	public Long getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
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
	
	
	

}
