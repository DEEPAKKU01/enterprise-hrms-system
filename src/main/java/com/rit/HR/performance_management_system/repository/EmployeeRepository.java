package com.rit.HR.performance_management_system.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.rit.HR.performance_management_system.entity.Employee;



public interface EmployeeRepository extends JpaRepository<Employee, Long>{
	
	Boolean existsByEmail(String email);
	String existsByEmpCode(String empCode);
	List<Employee > findByDepartment(String department);
	Page<Employee> findByDeletedFalse(Pageable pageable);
	List<Employee> findByDeletedFalse();

}
