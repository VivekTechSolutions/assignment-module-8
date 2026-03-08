package com.assignment.module_8.repository;

import java.util.Optional;

import com.assignment.module_8.entity.Employee;

public interface EmployeeRepository {

    Optional<Employee> findByEmail(String email);

    Employee save(Employee employee);
}