package com.automate.unittest.service;

import com.automate.unittest.dao.PatientDAOInterface;
import com.automate.unittest.dto.PatientRequestDTO;
import com.automate.unittest.dto.PatientResponseDTO;
import com.automate.unittest.exception.EmailAlreadyExistsException;
import com.automate.unittest.model.PatientEntity;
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
        List<PatientEntity> entities = Arrays.asList(
                new PatientEntity("John", "Doe", "john.doe@example.com", "123 Main St", null, null, null),
                new PatientEntity("Jane", "Smith", "jane.smith@example.com", "456 Elm St", null, null, null)
        );
        when(patientDAOInterface.findAll()).thenReturn(entities);

        List<PatientResponseDTO> responseDTOs = patientService.findAll();

        assertEquals(2, responseDTOs.size());
        assertTrue(responseDTOs.stream().anyMatch(dto -> dto.getFirstName().equals("John")));
        assertTrue(responseDTOs.stream().anyMatch(dto -> dto.getLastName().equals("Smith")));
    }

    @Test
    public void testCreatePatientSuccess() {
        PatientRequestDTO requestDTO = new PatientRequestDTO();
        requestDTO.setFirstName("John");
        requestDTO.setLastName("Doe");
        requestDTO.setEmail("john.doe@example.com");
        requestDTO.setAddress("123 Main St");

        when(patientDAOInterface.existsByEmail(anyString())).thenReturn(false);

        PatientResponseDTO responseDTO = patientService.createPatient(requestDTO);

        assertNotNull(responseDTO);
        assertEquals("John", responseDTO.getFirstName());
        assertEquals("Doe", responseDTO.getLastName());
    }

    @Test
    public void testCreatePatientEmailExists() {
        PatientRequestDTO requestDTO = new PatientRequestDTO();
        requestDTO.setFirstName("John");
        requestDTO.setLastName("Doe");
        requestDTO.setEmail("john.doe@example.com");
        requestDTO.setAddress("123 Main St");

        when(patientDAOInterface.existsByEmail(anyString())).thenReturn(true);

        assertThrows(EmailAlreadyExistsException.class, () -> patientService.createPatient(requestDTO));
    }

    @Test
    public void testUpdatePatientSuccess() {
        UUID uuid = UUID.randomUUID();
        PatientRequestDTO requestDTO = new PatientRequestDTO();
        requestDTO.setFirstName("Jane");
        requestDTO.setLastName("Smith");
        requestDTO.setEmail("jane.smith@example.com");

        when(patientDAOInterface.findById(uuid)).thenReturn(Optional.of(new PatientEntity("John", "Doe", "john.doe@example.com", "123 Main St", null, null, null)));
        when(patientDAOInterface.existsByEmail(anyString())).thenReturn(false);

        PatientResponseDTO responseDTO = patientService.updatePatient(uuid, requestDTO);

        assertNotNull(responseDTO);
        assertEquals("Jane", responseDTO.getFirstName());
        assertEquals("Smith", responseDTO.getLastName());
    }

    @Test
    public void testUpdatePatientEmailExists() {
        UUID uuid = UUID.randomUUID();
        PatientRequestDTO requestDTO = new PatientRequestDTO();
        requestDTO.setFirstName("Jane");
        requestDTO.setLastName("Smith");
        requestDTO.setEmail("john.doe@example.com");

        when(patientDAOInterface.findById(uuid)).thenReturn(Optional.of(new PatientEntity("John", "Doe", "john.doe@example.com", "123 Main St", null, null, null)));
        when(patientDAOInterface.existsByEmail(anyString())).thenReturn(true);

        assertThrows(EmailAlreadyExistsException.class, () -> patientService.updatePatient(uuid, requestDTO));
    }

    @Test
    public void testUpdatePatientNotFound() {
        UUID uuid = UUID.randomUUID();
        PatientRequestDTO requestDTO = new PatientRequestDTO();

        when(patientDAOInterface.findById(uuid)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> patientService.updatePatient(uuid, requestDTO));
    }

    @Test
    public void testDeletePatient() {
        UUID uuid = UUID.randomUUID();

        patientService.deletePatient(uuid);

        verify(patientDAOInterface).deleteById(uuid);
    }
}