package com.bai5.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    @GetMapping
    public ResponseEntity<?> getEmployees() {
        return ResponseEntity.ok("Sensitive HR Data");
    }
}