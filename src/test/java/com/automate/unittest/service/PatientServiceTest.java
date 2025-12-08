Certainly! Below is a JUnit 5 test class for the `PatientService` class using Mockito to mock its dependencies. This test class ensures that each method behaves as expected without performing any real I/O or time-based logic.

```java
package com.automate.unittest.service;

import com.automate.unittest.dao.PatientDAOInterface;
import com.automate.unittest.dto.PatientRequestDTO;
import com.automate.unittest.dto.PatientResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class PatientServiceTest {

    @Mock
    private PatientDAOInterface patientDAOInterface;

    @InjectMocks
    private PatientService patientService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testFindAll() {
        // Arrange
        List<PatientResponseDTO> expectedPatients = Arrays.asList(
                new PatientResponseDTO(UUID.randomUUID(), "John Doe", "Doe"),
                new PatientResponseDTO(UUID.randomUUID(), "Jane Smith", "Smith")
        );
        when(patientDAOInterface.findAll()).thenReturn(expectedPatients);

        // Act
        List<PatientResponseDTO> result = patientService.findAll();

        // Assert
        assertEquals(expectedPatients, result);
        verify(patientDAOInterface).findAll();
    }

    @Test
    public void testCreatePatient() {
        // Arrange
        UUID expectedId = UUID.randomUUID();
        PatientRequestDTO requestDTO = new PatientRequestDTO("John Doe", "Doe");
        when(patientDAOInterface.create(any(PatientRequestDTO.class))).thenReturn(expectedId);

        // Act
        PatientResponseDTO result = patientService.createPatient(requestDTO);

        // Assert
        assertNotNull(result);
        assertEquals(expectedId, result.getId());
        verify(patientDAOInterface).create(eq(requestDTO));
    }

    @Test
    public void testUpdatePatient() {
        // Arrange
        UUID uuid = UUID.randomUUID();
        PatientRequestDTO requestDTO = new PatientRequestDTO("John Doe", "Doe");
        when(patientDAOInterface.findById(uuid)).thenReturn(Optional.of(new PatientResponseDTO(UUID.randomUUID(), "Old Name", "Old Last")));
        when(patientDAOInterface.update(eq(uuid), eq(requestDTO))).thenReturn(Optional.of(new PatientResponseDTO(uuid, "John Doe", "Doe")));

        // Act
        PatientResponseDTO result = patientService.updatePatient(uuid, requestDTO);

        // Assert
        assertNotNull(result);
        assertEquals(uuid, result.getId());
        verify(patientDAOInterface).findById(eq(uuid));
        verify(patientDAOInterface).update(eq(uuid), eq(requestDTO));
    }

    @Test
    public void testDeletePatient() {
        // Arrange
        UUID uuid = UUID.randomUUID();
        when(patientDAOInterface.findById(uuid)).thenReturn(Optional.of(new PatientResponseDTO(UUID.randomUUID(), "John Doe", "Doe")));

        // Act
        patientService.deletePatient(uuid);

        // Assert
        verify(patientDAOInterface).findById(eq(uuid));
        verify(patientDAOInterface).deleteById(eq(uuid));
    }
}
```

### Explanation:
1. **Imports**: The test class includes necessary imports for JUnit 5 and Mockito.
2. **Annotations**:
   - `@Mock`: Creates a mock instance of `PatientDAOInterface`.
   - `@InjectMocks`: Creates an instance of `PatientService` with the mocked dependencies injected.
3. **Setup**: `MockitoAnnotations.openMocks(this)` initializes the mocks before each test method.
4. **Test Methods**:
   - `testFindAll()`: Tests the `findAll()` method to ensure it returns the correct list and verifies the DAO method call.
   - `testCreatePatient()`: Tests the `createPatient()` method to ensure it returns a new `PatientResponseDTO` with the correct ID and verifies the DAO method call.
   - `testUpdatePatient()`: Tests the `updatePatient()` method to ensure it returns an updated `PatientResponseDTO` and verifies both the findById and update methods are called.
   - `testDeletePatient()`: Tests the `deletePatient()` method to ensure it calls the deleteById method on the DAO.

This test class ensures that each method in `PatientService` is tested thoroughly without relying on any external systems or Spring context.