package com.rit.HR.performance_management_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rit.HR.performance_management_system.entity.Employee;
import com.rit.HR.performance_management_system.entity.Performance;

public interface PerformanceRepository extends JpaRepository<Performance, Long> {
	
	List<Performance> findByEmployee(Employee employee);

}
