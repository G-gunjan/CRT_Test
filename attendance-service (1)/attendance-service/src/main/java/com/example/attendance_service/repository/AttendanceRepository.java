//package com.example.attendance_service.repository;
//
//public class AttendanceRepository {
//
//}
package com.example.attendance_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.attendance_service.model.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Integer> {

    // Custom method to fetch by empId
    Attendance findByEmpId(int empId);
}