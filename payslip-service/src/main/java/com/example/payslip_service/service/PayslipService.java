//
//package com.example.payslip_service.service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//import com.example.payslip_service.model.*;
//import com.example.payslip_service.repository.PayslipRepository;
//
//@Service
//public class PayslipService {
//
//    @Autowired
//    private RestTemplate restTemplate;
//
//    @Autowired
//    private PayslipRepository repository;
//
//    public Payslip generatePayslip(int empId) {
//
//        Employee emp = restTemplate.getForObject(
//                "http://localhost:8081/employee/" + empId,
//                Employee.class
//        );
//
//        Attendance att = restTemplate.getForObject(
//                "http://localhost:8082/attendance/" + empId,
//                Attendance.class
//        );
//
//        double totalSalary = emp.getSalaryPerDay() * att.getDaysPresent();
//
//        Payslip payslip = new Payslip(
//                empId,
//                emp.getName(),
//                att.getDaysPresent(),
//                totalSalary
//        );
//
//        // SAVE TO DATABASE
//        return repository.save(payslip);
//    }
//}
package com.example.payslip_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.payslip_service.model.*;
import com.example.payslip_service.repository.PayslipRepository;

@Service
public class PayslipService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private PayslipRepository repository;

    public Payslip generatePayslip(int empId) {

        Employee emp = restTemplate.getForObject(
                "http://localhost:8081/employee/" + empId,
                Employee.class
        );

        Attendance att = restTemplate.getForObject(
                "http://localhost:8082/attendance/" + empId,
                Attendance.class
        );

        double totalSalary = emp.getSalaryPerDay() * att.getDaysPresent();

        Payslip payslip = new Payslip(
                empId,
                emp.getName(),
                att.getDaysPresent(),
                totalSalary
        );

        // SAVE TO DATABASE
        return repository.save(payslip);
    }
}