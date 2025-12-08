```java
package com.automate.unittest.exception;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

class GlobalExceptionHandlerTest {

    @InjectMocks
    private GlobalExceptionHandler exceptionHandler;

    @Mock
    private Logger logger;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testHandleValidationException() throws Exception {
        // Arrange
        MethodArgumentNotValidException ex = new MethodArgumentNotValidException(null, createFieldErrors());
        ResponseEntity<Map<String, String>> expectedResponse = new ResponseEntity<>(new HashMap<>(), HttpStatus.BAD_REQUEST);

        when(logger.warn(anyString())).thenReturn(null);
        
        // Act
        ResponseEntity<?> result = exceptionHandler.handleValidationException(ex);

        // Assert
        assertEquals(expectedResponse.getStatusCode(), result.getStatusCode());
    }

    @Test
    void testHandleEmailAlreadyExistsException() throws Exception {
        // Arrange
        EmailAlreadyExistsException ex = new EmailAlreadyExistsException("email@example.com");
        ResponseEntity<String> expectedResponse = new ResponseEntity<>("Email already exists", HttpStatus.CONFLICT);

        when(logger.error(anyString())).thenReturn(null);
        
        // Act
        ResponseEntity<?> result = exceptionHandler.handleEmailAlreadyExistsException(ex);

        // Assert
        assertEquals(expectedResponse.getStatusCode(), result.getStatusCode());
        assertTrue(result.getBody().contains("Email already exists"));
    }

    private List<FieldError> createFieldErrors() {
        Map<String, String> errors = new HashMap<>();
        errors.put("field1", "error1");
        errors.put("field2", "error2");

        FieldError fieldError1 = new FieldError("", "field1", null, false, null, null, null);
        FieldError fieldError2 = new FieldError("", "field2", null, false, null, null, null);

        List<FieldError> fieldErrors = new ArrayList<>();
        fieldErrors.add(fieldError1);
        fieldErrors.add(fieldError2);

        return fieldErrors;
    }
}
```

### Explanation:
- **Imports**: Necessary imports from JUnit 5 and Mockito are included.
- **Mocking**: The `Logger` dependency is mocked using Mockito to avoid logging during tests.
- **Test Methods**:
  - `testHandleValidationException`: Tests the handling of `MethodArgumentNotValidException`.
  - `testHandleEmailAlreadyExistsException`: Tests the handling of `EmailAlreadyExistsException`.
- **Helper Method**: `createFieldErrors` is used to create a list of `FieldError` objects for testing the validation exception handler.

This setup ensures that the tests are pure unit tests and do not rely on any external dependencies or Spring context.