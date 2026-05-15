package com.rit.HR.performance_management_system.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rit.HR.performance_management_system.dto.PerformanceRequestDTO;
import com.rit.HR.performance_management_system.dto.PerformanceResponseDTO;
import com.rit.HR.performance_management_system.services.PerformanceService;

@RestController
@RequestMapping("/api/performance")
public class PerformanceController {

	PerformanceService purepo;

	public PerformanceController(PerformanceService purepo) {
		this.purepo = purepo;
	}
	
	
	@PostMapping
	public PerformanceResponseDTO addReview(@RequestBody PerformanceRequestDTO dot) {
		return purepo.addReview(dot);
	}
	
	@GetMapping("/{employeeId}")
	public List<PerformanceResponseDTO> getEmployeeReviews(@PathVariable Long employeeId){
		return purepo.getEmployeeReview(employeeId);
	}
	
	@GetMapping
	public List<PerformanceResponseDTO> getAllReviews(){
		return purepo.getAllReviews();
		
	}
	
}
