package com.assignment.module_8.service;

import com.assignment.module_8.dto.EmployeeRequest;
import com.assignment.module_8.entity.Employee;

public interface EmployeeService {

    Employee createEmployee(EmployeeRequest request);
}