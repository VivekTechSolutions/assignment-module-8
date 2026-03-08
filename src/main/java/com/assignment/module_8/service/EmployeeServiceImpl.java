package com.assignment.module_8.service;

import org.springframework.stereotype.Service;

import com.assignment.module_8.dto.EmployeeRequest;
import com.assignment.module_8.entity.Employee;
import com.assignment.module_8.exception.DuplicateEmployeeException;
import com.assignment.module_8.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private static final String DUPLICATE_EMAIL_MESSAGE = "Employee already exists with email: ";

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee createEmployee(EmployeeRequest request) {
        validateDuplicateEmail(request.getEmail());

        Employee employee = mapToEmployee(request);
        return employeeRepository.save(employee);
    }

    private void validateDuplicateEmail(String email) {
        if (employeeRepository.findByEmail(email).isPresent()) {
            throw new DuplicateEmployeeException(DUPLICATE_EMAIL_MESSAGE + email);
        }
    }

    private Employee mapToEmployee(EmployeeRequest request) {
        return new Employee(
                request.getName(),
                request.getEmail(),
                request.getAge()
        );
    }
}