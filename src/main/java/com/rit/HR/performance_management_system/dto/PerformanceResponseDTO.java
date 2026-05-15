package com.rit.HR.performance_management_system.dto;

public class PerformanceResponseDTO {
	
	Long id;
	String reviewMonth;
	int rating;
	String comments;
	Boolean promotionEligible;
	public Long getId() {
		return id;
	}
	public void setId(long id) {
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
	@Override
	public String toString() {
		return "PerformanceResponseDTO [id=" + id + ", reviewMonth=" + reviewMonth + ", rating=" + rating
				+ ", comments=" + comments + ", promotionEligible=" + promotionEligible + "]";
	}

	
}
