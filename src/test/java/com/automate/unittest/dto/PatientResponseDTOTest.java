Here's a comprehensive JUnit 5 test class for the `PatientResponseDTO` class:

```java
package com.automate.unittest.dto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

public class PatientResponseDTOTest {

    private PatientResponseDTO patientResponseDTO;

    @BeforeEach
    public void setUp() {
        patientResponseDTO = new PatientResponseDTO();
    }

    @Test
    public void testGetId() {
        String id = "123";
        patientResponseDTO.setId(id);
        assertEquals(id, patientResponseDTO.getId());
    }

    @Test
    public void testSetId() {
        String id = "456";
        patientResponseDTO.setId(id);
        assertNotNull(patientResponseDTO.getId());
    }

    @Test
    public void testGetFirstName() {
        String firstName = "John";
        patientResponseDTO.setFirstName(firstName);
        assertEquals(firstName, patientResponseDTO.getFirstName());
    }

    @Test
    public void testSetFirstName() {
        String firstName = "Jane";
        patientResponseDTO.setFirstName(firstName);
        assertNotNull(patientResponseDTO.getFirstName());
    }

    @Test
    public void testGetLastName() {
        String lastName = "Doe";
        patientResponseDTO.setLastName(lastName);
        assertEquals(lastName, patientResponseDTO.getLastName());
    }

    @Test
    public void testSetLastName() {
        String lastName = "Smith";
        patientResponseDTO.setLastName(lastName);
        assertNotNull(patientResponseDTO.getLastName());
    }

    @Test
    public void testGetEmail() {
        String email = "john.doe@example.com";
        patientResponseDTO.setEmail(email);
        assertEquals(email, patientResponseDTO.getEmail());
    }

    @Test
    public void testSetEmail() {
        String email = "jane.smith@example.com";
        patientResponseDTO.setEmail(email);
        assertNotNull(patientResponseDTO.getEmail());
    }

    @Test
    public void testGetAddress() {
        String address = "123 Main St, Anytown, USA";
        patientResponseDTO.setAddress(address);
        assertEquals(address, patientResponseDTO.getAddress());
    }

    @Test
    public void testSetAddress() {
        String address = "456 Elm St, Anycity, USA";
        patientResponseDTO.setAddress(address);
        assertNotNull(patientResponseDTO.getAddress());
    }

    @Test
    public void testGetDateOfBirth() {
        LocalDate dateOfBirth = LocalDate.of(1990, 5, 20);
        patientResponseDTO.setDateOfBirth(dateOfBirth);
        assertEquals(dateOfBirth, patientResponseDTO.getDateOfBirth());
    }

    @Test
    public void testSetDateOfBirth() {
        LocalDate dateOfBirth = LocalDate.of(1985, 7, 15);
        patientResponseDTO.setDateOfBirth(dateOfBirth);
        assertNotNull(patientResponseDTO.getDateOfBirth());
    }

    @Test
    public void testToString() {
        String id = "789";
        String firstName = "Alice";
        String lastName = "Johnson";
        String email = "alice.johnson@example.com";
        String address = "789 Oak St,Anywhere, USA";
        LocalDate dateOfBirth = LocalDate.of(1980, 3, 25);

        patientResponseDTO.setId(id);
        patientResponseDTO.setFirstName(firstName);
        patientResponseDTO.setLastName(lastName);
        patientResponseDTO.setEmail(email);
        patientResponseDTO.setAddress(address);
        patientResponseDTO.setDateOfBirth(dateOfBirth);

        String expectedToString = "PatientResponseDTO{" +
                "id='" + id + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", address='" + address + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                '}';
        assertEquals(expectedToString, patientResponseDTO.toString());
    }
}
```

This test class includes tests for all the methods in the `PatientResponseDTO` class. It uses JUnit 5 assertions to verify that the getter and setter methods work correctly and that the `toString()` method produces the expected output.