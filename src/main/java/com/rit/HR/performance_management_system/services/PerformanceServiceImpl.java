package com.rit.HR.performance_management_system.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.rit.HR.performance_management_system.dto.PerformanceRequestDTO;
import com.rit.HR.performance_management_system.dto.PerformanceResponseDTO;
import com.rit.HR.performance_management_system.entity.Employee;
import com.rit.HR.performance_management_system.entity.Performance;
import com.rit.HR.performance_management_system.exception.ResourceNotFoundException;
import com.rit.HR.performance_management_system.repository.EmployeeRepository;
import com.rit.HR.performance_management_system.repository.PerformanceRepository;

@Service
public class PerformanceServiceImpl implements PerformanceService{
	
	PerformanceRepository prepo;
	EmployeeRepository    erepo;
	public PerformanceServiceImpl(PerformanceRepository prepo, EmployeeRepository erepo) {
		this.prepo = prepo;
		this.erepo = erepo;
	}
	
	@Override
	public PerformanceResponseDTO addReview(PerformanceRequestDTO dto) {
		
		Employee employee = erepo.findById(dto.getEmployeeId())
				.orElseThrow(()-> new ResourceNotFoundException("Employee not found"));
		
		Performance performance = new Performance();
		
		performance.setEmployee(employee);
		performance.setReviewMonth(dto.getReviewMonth());
		performance.setRating(dto.getRating());
		performance.setComments(dto.getComments());
		
		
		if(dto.getRating() >=4) {
			performance.setPromotionEligible(true);
		}
		else {
			performance.setPromotionEligible(false);
		}
		
		Performance saved = prepo.save(performance);
		
		return mapToDTO(saved);
	}
	
	@Override
	public List<PerformanceResponseDTO> getEmployeeReview(Long employeeId){
		Employee employee = erepo.findById(employeeId)
				.orElseThrow(()-> new ResourceNotFoundException("Employee not found"));
		
		return prepo.findByEmployee(employee)
				.stream()
				.map(this::mapToDTO)
				.collect(Collectors.toList());
	}
	
	public PerformanceResponseDTO mapToDTO(Performance performance) {
		PerformanceResponseDTO dto = new PerformanceResponseDTO();
		
		dto.setId(performance.getId());
		dto.setReviewMonth(performance.getReviewMonth());
		dto.setRating(performance.getRating());
		dto.setComments(performance.getComments());
		dto.setPromotionEligible(performance.getPromotionEligible());
		
		return dto;
	}

	@Override
	public List<PerformanceResponseDTO> getAllReviews(){
		return prepo.findAll()
				.stream()
				.map(this::mapToDTO)
				.toList();
				
	}

}
