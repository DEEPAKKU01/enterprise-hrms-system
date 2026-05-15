package com.rit.HR.performance_management_system.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rit.HR.performance_management_system.entity.Attendance;
import com.rit.HR.performance_management_system.services.AttendanceService;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {
	
	AttendanceService atrepo;

	public AttendanceController(AttendanceService atrepo) {
		this.atrepo = atrepo;
	}
	
	@PostMapping("/clock-in/{employeeId}")
	public String clockIn(@PathVariable Long employeeId) {
		
		return atrepo.clockIn(employeeId);
	}
	
	@PostMapping("/clock-out/{employeeId}")
	public String clockOut(@PathVariable Long employeeId) {
		return atrepo.clockOut(employeeId);
	}
	
	// Get all attendance records
    @GetMapping
    public List<Attendance> getAllAttendance() {
        return atrepo.getAllAttendance();
    }
    
    //view Attendance by employee
    @GetMapping("/{employeeId}")
    public List<Attendance> getAttendanceByEmployee(@PathVariable Long employeeId) {
    	return atrepo.getAttendanceByEmployee(employeeId);
    }

}
