//package com.example.attendance_service.controller;
//
//public class AttendanceController {
//
//}
package com.example.attendance_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.attendance_service.model.Attendance;
import com.example.attendance_service.repository.AttendanceRepository;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceRepository repository;

    // Add Attendance
    @PostMapping
    public Attendance addAttendance(@RequestBody Attendance att) {
        return repository.save(att);
    }

    // Get Attendance by Employee ID
    @GetMapping("/{empId}")
    public Attendance getAttendance(@PathVariable int empId) {
        return repository.findByEmpId(empId);
    }

    // Get All (optional)
    @GetMapping
    public java.util.List<Attendance> getAll() {
        return repository.findAll();
    }
}