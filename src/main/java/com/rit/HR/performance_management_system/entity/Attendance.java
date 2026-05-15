package com.rit.HR.performance_management_system.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity(name ="attendance")
public class Attendance extends BaseEntity{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	int id;
	LocalDate date;
	LocalDateTime checkIn;
	LocalDateTime checkOut;
	Double totalHours;
	String status;
	
	
	//ManyToOne Relationship
	


	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name ="employee_id")
	@JsonIgnoreProperties({"attendanceList", "address", "user", "hibernateLazyInitializer", "handler"})
	Employee employee;


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public LocalDate getDate() {
		return date;
	}


	public void setDate(LocalDate date) {
		this.date = date;
	}


	public LocalDateTime getCheckIn() {
		return checkIn;
	}


	public void setCheckIn(LocalDateTime checkIn) {
		this.checkIn = checkIn;
	}


	public LocalDateTime getCheckOut() {
		return checkOut;
	}


	public void setCheckOut(LocalDateTime checkOut) {
		this.checkOut = checkOut;
	}


	public Double getTotalHours() {
		return totalHours;
	}


	public void setTotalHours(Double totalHours) {
		this.totalHours = totalHours;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public Employee getEmployee() {
		return employee;
	}


	public void setEmployee(Employee employee) {
		this.employee = employee;
	}
	
	

}
