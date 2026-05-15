package com.rit.HR.performance_management_system.services;

import java.util.List;

import org.springframework.data.domain.Page;
import com.rit.HR.performance_management_system.dto.EmployeeRequestDTO;
import com.rit.HR.performance_management_system.dto.EmployeeResponseDTO;

public interface EmployeeService 
{
	
	EmployeeResponseDTO createEmployee(EmployeeRequestDTO dto);
	
	EmployeeResponseDTO getEmployee(Long id);
	
	List<EmployeeResponseDTO> getAllEmployees();
	
	EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO dto);
	
	Page<EmployeeResponseDTO> getEmployees(int page, int size, String sortBy, String direction);
	
	public List<EmployeeResponseDTO> getByDepartment(String department);
	
	void deleteEmployee(Long id);

	
}
