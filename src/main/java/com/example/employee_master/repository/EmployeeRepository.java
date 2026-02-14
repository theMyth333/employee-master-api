package com.example.employee_master.repository;

import com.example.employee_master.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}

// JpaRepository provides:
// save()
// findById()
// findAll()
// deleteById()
// existsById()