package com.sahil.employee_management_system.controller;
import com.sahil.employee_management_system.entity.Employee;
import com.sahil.employee_management_system.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
@RestController@Tag(name="Employee API", description = "Employee CRUD operation")
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {


        private final EmployeeService employeeService;

        public EmployeeController(EmployeeService employeeService) {
            this.employeeService = employeeService;
        }
        @Operation(summary = "Insert Employee")
        @PostMapping
        public ResponseEntity<Employee> add(@Valid @RequestBody Employee employee) {

            return new ResponseEntity<>(employeeService.addEmployee(employee), HttpStatus.CREATED);
        }
    @Operation(summary = "Get all employees")
        @GetMapping
        public List<Employee> getAll() {
            return employeeService.getAllEmployees();
        }
    @Operation(summary = "Get employee by id")
        @GetMapping("/{id}")
        public Employee getById(@PathVariable Long id) {
            return employeeService.getEmployeeById(id);
        }
        @Operation(summary = "Edit Employee")
        @PutMapping("/{id}")
        public Employee update(@PathVariable Long id,@Valid @RequestBody Employee employee) {
            return employeeService.updateEmployee(id, employee);
        }
        @Operation(summary = "Delete Employee")
        @DeleteMapping("/{id}")
        public String delete(@PathVariable Long id) {
            employeeService.deleteEmployee(id);
            return "Employee deleted successfully";
        }
    }
