package com.sahil.employee_management_system.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HelloController {


        @GetMapping("/hello")
        public String hello() {
            return "Hello, Employee Management System!";
        }
    }



