package com.assignment.module_8.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeRequestValidationTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void shouldPassValidationWhenRequestIsValid() {
        EmployeeRequest request = new EmployeeRequest("Vivek", "vivek@example.com", 25);

        Set<ConstraintViolation<EmployeeRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }

    @Test
    void shouldFailValidationWhenNameIsBlank() {
        EmployeeRequest request = new EmployeeRequest("", "vivek@example.com", 25);

        Set<ConstraintViolation<EmployeeRequest>> violations = validator.validate(request);

        assertEquals(1, violations.size());
        ConstraintViolation<EmployeeRequest> violation = violations.iterator().next();
        assertEquals("Name is required", violation.getMessage());
    }

    @Test
    void shouldFailValidationWhenEmailIsInvalid() {
        EmployeeRequest request = new EmployeeRequest("Vivek", "invalid-email", 25);

        Set<ConstraintViolation<EmployeeRequest>> violations = validator.validate(request);

        assertEquals(1, violations.size());
        ConstraintViolation<EmployeeRequest> violation = violations.iterator().next();
        assertEquals("Email must be valid", violation.getMessage());
    }

    @Test
    void shouldFailValidationWhenAgeIsLessThan18() {
        EmployeeRequest request = new EmployeeRequest("Vivek", "vivek@example.com", 16);

        Set<ConstraintViolation<EmployeeRequest>> violations = validator.validate(request);

        assertEquals(1, violations.size());
        ConstraintViolation<EmployeeRequest> violation = violations.iterator().next();
        assertEquals("Age must be at least 18", violation.getMessage());
    }
}