//package com.example.payslip_service.repository;
//
//public class PayslipRepository {
//
//}
package com.example.payslip_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.payslip_service.model.Payslip;

public interface PayslipRepository extends JpaRepository<Payslip, Integer> {
}