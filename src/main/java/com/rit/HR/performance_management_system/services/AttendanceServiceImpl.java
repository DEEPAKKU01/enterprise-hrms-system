package com.rit.HR.performance_management_system.services;


import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.rit.HR.performance_management_system.entity.Attendance;
import com.rit.HR.performance_management_system.entity.Employee;
import com.rit.HR.performance_management_system.exception.ResourceNotFoundException;
import com.rit.HR.performance_management_system.repository.AttendanceRepository;
import com.rit.HR.performance_management_system.repository.EmployeeRepository;



@Service
public class AttendanceServiceImpl  implements AttendanceService{
	
	AttendanceRepository atrepo;
	EmployeeRepository erepo;
	public AttendanceServiceImpl(AttendanceRepository atrepo, EmployeeRepository erepo) {
		super();
		this.atrepo = atrepo;
		this.erepo = erepo;
	}
	
	@Override
	public String clockIn(Long employeeId) {
		Employee employee = erepo.findById(employeeId)
				.orElseThrow(()-> new ResourceNotFoundException("Employee not found"));
		LocalDate today= LocalDate.now();
		
		atrepo.findByEmployeeAndDate(employee, today)
		.ifPresent(a -> {
			throw new RuntimeException("Already clocked in today");
		});
		
		Attendance attendance = new Attendance();
		
		attendance.setEmployee(employee);
		attendance.setDate(today);
		attendance.setCheckIn(LocalDateTime.now());
		attendance.setStatus("PRESENT");
		
		atrepo.save(attendance);
		
		return "Clock-in successful";
	}

	
	@Override
	public String clockOut(Long employeeId) {
		Employee employee = erepo.findById(employeeId)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
		
		LocalDate todayDate = LocalDate.now();
		
		Attendance attendance = atrepo
				.findByEmployeeAndDate(employee, todayDate)
				.orElseThrow(() -> new RuntimeException("No Clock-in found for today"));
		
		LocalDateTime checkOutTime = LocalDateTime.now();
		
		attendance.setCheckOut(checkOutTime);
		
		double hours = Duration.between(attendance.getCheckIn(),checkOutTime).toHours();
		
		attendance.setTotalHours(hours);
		
		if(hours < 8) {
			attendance.setStatus("HALF-DAY");
		}
		else {
			attendance.setStatus("PRESENT");
		}
		
		atrepo.save(attendance);
		return "Clock-out successful";
	}
	
	// Get All Attendance Records
    @Override
    public List<Attendance> getAllAttendance() {
        return atrepo.findAll();
    }
    
    @Override
    public List<Attendance> getAttendanceByEmployee(Long employeeId) {
    	Employee employee = erepo.findById(employeeId)
    			.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
    	
    	return atrepo.findByEmployee(employee);
    }
}
