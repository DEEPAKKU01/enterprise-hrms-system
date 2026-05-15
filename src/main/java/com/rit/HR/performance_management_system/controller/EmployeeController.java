package com.rit.HR.performance_management_system.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rit.HR.performance_management_system.dto.EmployeeRequestDTO;
import com.rit.HR.performance_management_system.dto.EmployeeResponseDTO;
import com.rit.HR.performance_management_system.services.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
	
	EmployeeService serve;
	
	
	public EmployeeController(EmployeeService serve) {
		this.serve = serve;
	}

	@PostMapping
	public EmployeeResponseDTO createEmployee(@Valid @RequestBody EmployeeRequestDTO dto) {
		return serve.createEmployee(dto);
	}
	
	@GetMapping("/{id}")
	public EmployeeResponseDTO getEmployee(@PathVariable Long id) {
		return serve.getEmployee(id);
	}
	
	@GetMapping
	public List<EmployeeResponseDTO> getAllEmployees(){
		return serve.getAllEmployees();
	}
	
	@PutMapping("/{id}")
	public EmployeeResponseDTO updateEmployee(@PathVariable Long id,@Valid @RequestBody EmployeeRequestDTO dto) {
		return serve.updateEmployee(id, dto);
	}
	
	@DeleteMapping("/{id}")
	public String deleteEmployee(@PathVariable Long id) {
		serve.deleteEmployee(id);
		return "Employee deleted";
	}
	
	@GetMapping("/page")
	public Page<EmployeeResponseDTO> getEmployees(
		@RequestParam(defaultValue = "0") int page,
		@RequestParam(defaultValue = "id") String sortBy,
		@RequestParam(defaultValue = "asc") String direction,
		@RequestParam(defaultValue = "5") int size) {
		
		return serve.getEmployees(page, size, sortBy, direction);
	}
	
	@GetMapping("/department/{dept}")
	public List<EmployeeResponseDTO> getByDepartment(@PathVariable String dept){
		
		return serve.getByDepartment(dept);
	}

}
