package com.sahil.employee_management_system.service;

import com.sahil.employee_management_system.Exception.DuplicateEmailException;
import com.sahil.employee_management_system.Exception.EmployeeNotFoundException;
import com.sahil.employee_management_system.entity.Employee;
import com.sahil.employee_management_system.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void duplicateEmailError()
    {
        Employee employee =new Employee();
        employee.setEmail("a@b.com");
        when(employeeRepository.existsByEmail("a@b.com")).thenReturn(true);
        assertThrows(DuplicateEmailException.class,()->employeeService.addEmployee(employee));}


@Test
void ifIdNoFound() {
    when(employeeRepository.findById(99L)).thenReturn(Optional.empty());
    assertThrows(EmployeeNotFoundException.class,
            () -> employeeService.getEmployeeById(99L));
}
}