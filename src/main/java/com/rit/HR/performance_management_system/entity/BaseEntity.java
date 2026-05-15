package com.rit.HR.performance_management_system.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public class BaseEntity {

	
	@CreatedDate
	@Column(updatable = false)
	
	LocalDateTime createdAt;
	
	@LastModifiedDate
	LocalDateTime updatedAt;
	
	boolean deleted = false;

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpadatedAt() {
		return updatedAt;
	}

	public void setUpadatedAt(LocalDateTime upadatedAt) {
		this.updatedAt = upadatedAt;
	}

	public boolean isDeleted() {
		return deleted;
	}

	public void setDeleted(boolean deleted) {
		this.deleted = deleted;
	}
	
	
}
