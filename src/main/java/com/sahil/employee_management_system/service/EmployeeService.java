package com.sahil.employee_management_system.service;
import com.sahil.employee_management_system.Exception.DuplicateEmailException;
import com.sahil.employee_management_system.Exception.EmployeeNotFoundException;
import com.sahil.employee_management_system.entity.Employee;
import com.sahil.employee_management_system.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class EmployeeService {

        private final EmployeeRepository employeeRepository;

        public EmployeeService(EmployeeRepository employeeRepository) {
            this.employeeRepository = employeeRepository;
        }

        public Employee addEmployee(Employee employee) {
            if(employeeRepository.existsByEmail(employee.getEmail()))
            {
                throw new DuplicateEmailException(" Email already exists");
            }
            return employeeRepository.save(employee);
        }

        public List<Employee> getAllEmployees() {
            return employeeRepository.findAll();
        }

        public Employee getEmployeeById(Long id) {
            return employeeRepository.findById(id)
                    .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id " + id));
        }

        public Employee updateEmployee(Long id, Employee updated) {
            Employee existing = getEmployeeById(id);
            existing.setName(updated.getName());
            existing.setEmail(updated.getEmail());

            existing.setPhone(updated.getPhone());
            existing.setDepartment(updated.getDepartment());
            existing.setDesignation(updated.getDesignation());
            existing.setSalary(updated.getSalary());
            existing.setJoiningDate(updated.getJoiningDate());
            return employeeRepository.save(existing);
        }

        public void deleteEmployee(Long id) {
            Employee existing = getEmployeeById(id);
            employeeRepository.delete(existing);
        }
    }
