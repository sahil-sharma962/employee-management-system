package com.sahil.employee_management_system.repository;

import com.sahil.employee_management_system.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {

boolean existsByEmail(String email);
}
