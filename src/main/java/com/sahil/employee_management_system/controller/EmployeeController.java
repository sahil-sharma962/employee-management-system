package com.sahil.employee_management_system.controller;
import com.sahil.employee_management_system.entity.Employee;
import com.sahil.employee_management_system.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {


        private final EmployeeService employeeService;

        public EmployeeController(EmployeeService employeeService) {
            this.employeeService = employeeService;
        }

        @PostMapping
        public ResponseEntity<Employee> add(@Valid @RequestBody Employee employee) {

            return new ResponseEntity<>(employeeService.addEmployee(employee), HttpStatus.CREATED);
        }

        @GetMapping
        public List<Employee> getAll() {
            return employeeService.getAllEmployees();
        }

        @GetMapping("/{id}")
        public Employee getById(@PathVariable Long id) {
            return employeeService.getEmployeeById(id);
        }

        @PutMapping("/{id}")
        public Employee update(@PathVariable Long id,@Valid @RequestBody Employee employee) {
            return employeeService.updateEmployee(id, employee);
        }

        @DeleteMapping("/{id}")
        public String delete(@PathVariable Long id) {
            employeeService.deleteEmployee(id);
            return "Employee deleted successfully";
        }
    }
