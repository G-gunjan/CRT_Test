//package com.example.payslip_service.model;
//
//public class Payslip {
//
//}
package com.example.payslip_service.model;

import jakarta.persistence.*;

@Entity
public class Payslip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int empId;
    private String name;
    private int daysWorked;
    private double totalSalary;

    public Payslip() {}

    public Payslip(int empId, String name, int daysWorked, double totalSalary) {
        this.empId = empId;
        this.name = name;
        this.daysWorked = daysWorked;
        this.totalSalary = totalSalary;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getEmpId() { return empId; }
    public void setEmpId(int empId) { this.empId = empId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getDaysWorked() { return daysWorked; }
    public void setDaysWorked(int daysWorked) { this.daysWorked = daysWorked; }

    public double getTotalSalary() { return totalSalary; }
    public void setTotalSalary(double totalSalary) { this.totalSalary = totalSalary; }
}