package com.rit.HR.performance_management_system.services;

import java.util.List;

import com.rit.HR.performance_management_system.entity.Attendance;

public interface AttendanceService {
	
	String clockIn(Long employeeId);
	String clockOut(Long employeeId);
	List<Attendance> getAllAttendance();
	List<Attendance> getAttendanceByEmployee(Long employeeId);


}
