package com.assignment.module_8.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.lang.reflect.Method;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler globalExceptionHandler;

    @BeforeEach
    void setUp() {
        globalExceptionHandler = new GlobalExceptionHandler();
    }

    @Test
    void shouldHandleDuplicateEmployeeException() {
        DuplicateEmployeeException exception =
                new DuplicateEmployeeException("Employee already exists with email: vivek@example.com");

        ResponseEntity<Map<String, String>> response =
                globalExceptionHandler.handleDuplicateEmployeeException(exception);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(
                "Employee already exists with email: vivek@example.com",
                response.getBody().get("error")
        );
    }

    @Test
    void shouldHandleValidationException() throws NoSuchMethodException {
        BeanPropertyBindingResult bindingResult =
                new BeanPropertyBindingResult(new Object(), "employeeRequest");

        bindingResult.addError(new FieldError("employeeRequest", "name", "Name is required"));
        bindingResult.addError(new FieldError("employeeRequest", "email", "Email must be valid"));

        Method method = DummyController.class.getDeclaredMethod("dummyMethod", DummyRequest.class);
        MethodParameter methodParameter = new MethodParameter(method, 0);

        MethodArgumentNotValidException exception =
                new MethodArgumentNotValidException(methodParameter, bindingResult);

        ResponseEntity<Map<String, String>> response =
                globalExceptionHandler.handleValidationException(exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Name is required", response.getBody().get("name"));
        assertEquals("Email must be valid", response.getBody().get("email"));
    }

    private static class DummyController {
        public void dummyMethod(DummyRequest request) {
        }
    }

    private static class DummyRequest {
    }
}
