```java
package com.automate.unittest.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class PatientRequestDTOTest {

    @Mock
    private String firstName;

    @Mock
    private String lastName;

    @Mock
    private String email;

    @Mock
    private String address;

    @Mock
    private LocalDate dateOfBirth;

    @Mock
    private LocalDate dateOfAdmit;

    @Mock
    private LocalDate dateOfDischarge;

    @InjectMocks
    private PatientRequestDTO patientRequestDTO;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGettersAndSetters() {
        String firstNameValue = "John";
        String lastNameValue = "Doe";
        String emailValue = "john.doe@example.com";
        String addressValue = "123 Main St";
        LocalDate dateOfBirthValue = LocalDate.of(1990, 1, 1);
        LocalDate dateOfAdmitValue = LocalDate.of(2022, 1, 1);
        LocalDate dateOfDischargeValue = LocalDate.of(2022, 1, 31);

        patientRequestDTO.setFirstName(firstNameValue);
        assertEquals(firstNameValue, patientRequestDTO.getFirstName());

        patientRequestDTO.setLastName(lastNameValue);
        assertEquals(lastNameValue, patientRequestDTO.getLastName());

        patientRequestDTO.setEmail(emailValue);
        assertEquals(emailValue, patientRequestDTO.getEmail());

        patientRequestDTO.setAddress(addressValue);
        assertEquals(addressValue, patientRequestDTO.getAddress());

        patientRequestDTO.setDateOfBirth(dateOfBirthValue);
        assertEquals(dateOfBirthValue, patientRequestDTO.getDateOfBirth());

        patientRequestDTO.setDateOfAdmit(dateOfAdmitValue);
        assertEquals(dateOfAdmitValue, patientRequestDTO.getDateOfAdmit());

        patientRequestDTO.setDateOfDischarge(dateOfDischargeValue);
        assertEquals(dateOfDischargeValue, patientRequestDTO.getDateOfDischarge());
    }

    @Test
    public void testToString() {
        String firstNameValue = "John";
        String lastNameValue = "Doe";
        String emailValue = "john.doe@example.com";
        String addressValue = "123 Main St";
        LocalDate dateOfBirthValue = LocalDate.of(1990, 1, 1);
        LocalDate dateOfAdmitValue = LocalDate.of(2022, 1, 1);
        LocalDate dateOfDischargeValue = LocalDate.of(2022, 1, 31);

        when(patientRequestDTO.getFirstName()).thenReturn(firstNameValue);
        when(patientRequestDTO.getLastName()).thenReturn(lastNameValue);
        when(patientRequestDTO.getEmail()).thenReturn(emailValue);
        when(patientRequestDTO.getAddress()).thenReturn(addressValue);
        when(patientRequestDTO.getDateOfBirth()).thenReturn(dateOfBirthValue);
        when(patientRequestDTO.getDateOfAdmit()).thenReturn(dateOfAdmitValue);
        when(patientRequestDTO.getDateOfDischarge()).thenReturn(dateOfDischargeValue);

        String expectedToString = "PatientRequestDTO{" +
                "firstName='" + firstNameValue + '\'' +
                ", lastName='" + lastNameValue + '\'' +
                ", email='" + emailValue + '\'' +
                ", address='" + addressValue + '\'' +
                ", dateOfBirth=" + dateOfBirthValue +
                ", dateOfAdmit=" + dateOfAdmitValue +
                ", dateOfDischarge=" + dateOfDischargeValue +
                '}';

        assertEquals(expectedToString, patientRequestDTO.toString());
    }
}
```

This Java test class `PatientRequestDTOTest` uses JUnit 5 and Mockito to test the methods of the `PatientRequestDTO` class. It includes tests for the getters and setters as well as a test for the `toString` method. The tests are designed to be pure unit tests without relying on any external context or real I/O operations.