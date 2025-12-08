```java
package com.automate.unittest.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EmailAlreadyExistsExceptionTest {

    @Test
    public void testEmailAlreadyExistsException() {
        // Create an instance of the exception with a message
        String errorMessage = "Email already exists";
        EmailAlreadyExistsException exception = new EmailAlreadyExistsException(errorMessage);

        // Verify that the exception is not null and has the correct error message
        assertNotNull(exception);
        assertEquals(errorMessage, exception.getMessage());

        // Verify that the toString method returns the correct string representation
        String expectedToString = "EmailAlreadyExistsException: " + errorMessage;
        assertEquals(expectedToString, exception.toString());
    }
}
```

This test class, `EmailAlreadyExistsExceptionTest`, tests the `EmailAlreadyExistsException` class from the specified package. It includes a single test method that creates an instance of the exception with a custom error message, verifies that the exception is not null and has the correct error message, and checks that the `toString` method returns the expected string representation. The test does not use any mocks or perform any I/O operations, adhering to the constraints provided.