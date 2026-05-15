package com.rit.HR.performance_management_system.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class EmployeeRequestDTO {
	
	//for create/update
	
	
	@NotBlank(message = "Employee code is required")
	public String empCode;
	
	@NotBlank(message = "Name is required")
	public String name;
	
	@NotBlank(message = "Invalid email format")
	public String email;
	
	@NotBlank(message = "Phone number is required")
	public String phone;
	
	@NotBlank(message = "Department is required")
	public String department;
	
	@NotNull(message = "Salary is required")
	@Positive
	public Double salary;
	
	public LocalDate hireDate;
	
	//Address field
	
	public String city;
	public String state;
	public String street;
	public String getEmpcode() {
		return empCode;
	}
	public void setEmpcode(String empcode) {
		this.empCode = empcode;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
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
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public Double getSalary() {
		return salary;
	}
	public void setSalary(Double salary) {
		this.salary = salary;
	}
	public LocalDate getHireDate() {
		return hireDate;
	}
	public void setHireDate(LocalDate hireDate) {
		this.hireDate = hireDate;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	
	
	

}
