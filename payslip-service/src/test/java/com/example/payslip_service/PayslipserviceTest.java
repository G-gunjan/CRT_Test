//package com.example.payslip_service;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//import org.junit.jupiter.api.Test;
//
//class PayslipserviceTest {
//
//	@Test
//	void test() {
//		fail("Not yet implemented");
//	}
//
//}
package com.example.payslip_service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.example.payslip_service.model.Payslip;

class PayslipserviceTest {

    @Test
    void testSalaryCalculation() {

        int empId = 1;
        String name = "Gunjan";
        int daysWorked = 20;
        double salaryPerDay = 1000;

        double expectedSalary = daysWorked * salaryPerDay;

        Payslip payslip = new Payslip(empId, name, daysWorked, expectedSalary);

        assertEquals(20000, payslip.getTotalSalary());
    }

    @Test
    void testEmployeeName() {

        Payslip payslip = new Payslip(1, "Gunjan", 20, 20000);

        assertEquals("Gunjan", payslip.getName());
    }

    @Test
    void testDaysWorked() {

        Payslip payslip = new Payslip(1, "Gunjan", 20, 20000);

        assertEquals(20, payslip.getDaysWorked());
    }
}