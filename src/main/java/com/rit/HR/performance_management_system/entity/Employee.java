package com.rit.HR.performance_management_system.entity;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity(name ="Employee")
public class Employee extends BaseEntity{
	
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	
	Long id;
	String empCode;
	String name;
	String email;
	String phone;
	String department;
	Double salary;
	LocalDate hireDate;
	
	
	
	//Relationship with Address
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmpCode() {
		return empCode;
	}

	public void setEmpCode(String empCode) {
		this.empCode = empCode;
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

	public void setSalary(Double Salary) {
		this.salary = Salary;
	}

	public LocalDate getHireDate() {
		return hireDate;
	}

	public void setHiredate(LocalDate hireDate) {
		this.hireDate = hireDate;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<Attendance> getAttendances() {
		return attendances;
	}

	public void setAttendances(List<Attendance> attendances) {
		this.attendances = attendances;
	}

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "address_id")
	@JsonIgnoreProperties({"employee"})
	Address address;
	
	//Relationship with user
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "user_id")
	@JsonIgnoreProperties({"employee"})
	User user;
	
	//Relationship with Attendance
	
	@OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
	@JsonIgnoreProperties({"employee"})
	List<Attendance> attendances;
}
