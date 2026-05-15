package com.rit.HR.performance_management_system.services;


import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.rit.HR.performance_management_system.dto.EmployeeRequestDTO;
import com.rit.HR.performance_management_system.dto.EmployeeResponseDTO;
import com.rit.HR.performance_management_system.entity.Address;
import com.rit.HR.performance_management_system.entity.Employee;
import com.rit.HR.performance_management_system.exception.ResourceNotFoundException;
import com.rit.HR.performance_management_system.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService
{
	
	EmployeeRepository erepo;
	
	
	public EmployeeServiceImpl(EmployeeRepository erepo) {
		this.erepo = erepo;
	}
	@Override
	public EmployeeResponseDTO createEmployee(EmployeeRequestDTO dto)
	{
		if(erepo.existsByEmail(dto.getEmail())) {
			throw new RuntimeException("Email Already");
			
		}
		
		//ADDRESS
//		Address address=Address.builder()
//				.city(dto.getCity())
//				.state(dto.getState())
//		.street(dto.getStreet())
//		.build();
		
		Address address = new Address();
		address.setCity(dto.getCity());
		address.setState(dto.getState());
		address.setStreet(dto.getStreet());
		
		
		//EMPLOYEE
//		Employee employee=Employee.builder()
//				.empCode(dto.getEmpcode())
//				.name(dto.getName())
//				.email(dto.getEmail())
//				.phone(dto.getPhone())
//				.department(dto.getDepartment())
//				.salary(dto.getSalary())
//				.hireDate(dto.getHireDate())
//				.address(address)
//				.build();
		
		Employee employee = new Employee();
		employee.setEmpCode(dto.getEmpcode());
		employee.setName(dto.getName());
		employee.setEmail(dto.getEmail());
		employee.setPhone(dto.getPhone());
		employee.setDepartment(dto.getDepartment());
		employee.setSalary(dto.getSalary());
		employee.setHiredate(dto.getHireDate());
		employee.setAddress(address);
		
		Employee saved=erepo.save(employee);
		return mapToResponse(saved);
	}
	
	@Override
	public EmployeeResponseDTO getEmployee(Long id) {
		Employee emp =erepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found:"+ id));
		return mapToResponse(emp);
	}
	
	@Override
	public List<EmployeeResponseDTO> getAllEmployees(){
		return erepo.findAll()
				.stream()
				.map(this::mapToResponse)
				.toList();
	}
	
	@Override
	public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO dto) {
		Employee emp= erepo.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found"));
		
		emp.setName(dto.getName());
		emp.setDepartment(dto.getDepartment());
		emp.setSalary(dto.getSalary());
		
		return mapToResponse(erepo.save(emp));
		
	}
	
	@Override
	public Page<EmployeeResponseDTO> getEmployees(int page, int size, String sortBy, String direction){
		Sort sort=direction.equalsIgnoreCase("desc")
				? Sort.by(sortBy).descending()
						:Sort.by(sortBy).ascending();
		
		Pageable pageable = PageRequest.of(page, size, sort);
		
		Page<Employee> employeePage = erepo.findAll(pageable);
		
		return employeePage.map(this::mapToResponse);
	}
	
	@Override
	public List<EmployeeResponseDTO> getByDepartment(String department) {

	    List<Employee> employees = erepo.findByDepartment(department);

	    return employees.stream()
	            .map(this::mapToResponse)
	            .toList();
	}
	
	@Override
	public void deleteEmployee(Long id) {
		Employee emp = erepo.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Employee not found"));
		emp.setDeleted(true);
		erepo.save(emp);
		}
	
	public EmployeeResponseDTO mapToResponse(Employee emp) {
		return EmployeeResponseDTO.builder()
				.id(emp.getId())
				.empCode(emp.getEmpCode())
				.name (emp.getName())
				.email(emp.getEmail())
				.phone(emp.getPhone())
				.department(emp.getDepartment())
				.salary(emp.getSalary())
				.hireDate(emp.getHireDate())
				.city(emp.getAddress().getCity())
				.state(emp.getAddress().getState())
				.street(emp.getAddress().getStreet())
				.build();
	}
	
}	
	



