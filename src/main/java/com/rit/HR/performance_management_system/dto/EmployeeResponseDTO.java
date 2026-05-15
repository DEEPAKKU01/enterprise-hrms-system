package com.rit.HR.performance_management_system.dto;
//
//import io.micrometer.core.instrument.binder.httpcomponents.hc5.MicrometerHttpRequestExecutor.Builder;
//
//public class EmployeeResponseDTO {
//	
//	//for output
//	
//	public int id;
//	public String empCode;
//	public String name;
//	public String email;
//	public String phone;
//	public String department;
//	public String salary;
//	public String hiredate;
//	
//	
//	public String city;
//	public String state;
//	public String street;
//	
//	//Private constructor used by builder
//	
//    public EmployeeResponseDTO(Builder builder) {
//    	this.id=builder.id;
//    	this.empCode=builder.empCode;
//    	this.name=builder.name;
//    	this.email=builder.email;
//    	this.phone=builder.phone;
//    	this.department=builder.department;
//    	this.salary=builder.salary;
//    	this.hireDate=builder.hireDate;
//    	this.city=builder.city;
//    	this.state=builder.state;
//    	this.street=builder.street;
//    	}
//    
//    public static Builder builder() {
//    	return new Builder();
//    }
//
//	public static class builder{
//		public int id;
//		public String empCode;
//		public String name;
//		public String email;
//		public String phone;
//		public String department;
//		public String salary;
//		public String hiredate;
//		
//		
//		public String city;
//		public String state;
//		public String street;	
//	}
//}

//package com.deepak.hrms.dto;

import java.time.LocalDate;

public class EmployeeResponseDTO {

    private Long id;
    private String empCode;
    private String name;
    private String email;
    private String phone;
    private String department;
    private Double salary;
    private LocalDate hireDate;

    private String city;
    private String state;
    private String street;

    // Private constructor used by Builder
    private EmployeeResponseDTO(Builder builder) {
        this.id = builder.id;
        this.empCode = builder.empCode;
        this.name = builder.name;
        this.email = builder.email;
        this.phone = builder.phone;
        this.department = builder.department;
        this.salary = builder.salary;
        this.hireDate = builder.hireDate;
        this.city = builder.city;
        this.state = builder.state;
        this.street = builder.street;
    }

    // Static builder method
    public static Builder builder() {
        return new Builder();
    }

    // Builder class
    public static class Builder {

        private Long id;
        private String empCode;
        private String name;
        private String email;
        private String phone;
        private String department;
        private Double salary;
        private LocalDate hireDate;

        private String city;
        private String state;
        private String street;

        public Builder id(long i) {
            this.id = i;
            return this;
        }

        public Builder empCode(String empCode) {
            this.empCode = empCode;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder department(String department) {
            this.department = department;
            return this;
        }

        public Builder salary(Double string) {
            this.salary = string;
            return this;
        }

        public Builder hireDate(LocalDate hireDate) {
            this.hireDate = hireDate;
            return this;
        }

        public Builder city(String city) {
            this.city = city;
            return this;
        }

        public Builder state(String state) {
            this.state = state;
            return this;
        }

        public Builder street(String street) {
            this.street = street;
            return this;
        }

        public EmployeeResponseDTO build() {
            return new EmployeeResponseDTO(this);
        }
    }

    // Getters

    public Long getId() {
        return id;
    }

    public String getEmpCode() {
        return empCode;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getDepartment() {
        return department;
    }

    public Double getSalary() {
        return salary;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getStreet() {
        return street;
    }
}
