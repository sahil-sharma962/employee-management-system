package com.sahil.employee_management_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class EmployeeManagementSystemApplication {

	public static void main(String[] args) {


		ApplicationContext context =SpringApplication.run(EmployeeManagementSystemApplication.class, args);

	}

}
