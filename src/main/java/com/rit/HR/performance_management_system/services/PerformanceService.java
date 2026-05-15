package com.rit.HR.performance_management_system.services;

import java.util.List;

import com.rit.HR.performance_management_system.dto.PerformanceRequestDTO;
import com.rit.HR.performance_management_system.dto.PerformanceResponseDTO;

public interface PerformanceService {
	
	PerformanceResponseDTO addReview(PerformanceRequestDTO dto);
	
	List<PerformanceResponseDTO> getEmployeeReview(Long employeeId);
	
	List<PerformanceResponseDTO> getAllReviews();

	

}
