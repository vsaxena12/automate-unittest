package com.automate.unittest.controller;

import com.automate.unittest.dto.PatientRequestDTO;
import com.automate.unittest.dto.PatientResponseDTO;
import com.automate.unittest.service.PatientService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class PatientControllerTest {

    @Mock
    private PatientService patientService;

    @InjectMocks
    private PatientController patientController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testFindAll() {
        List<PatientResponseDTO> patientResponseDTOS = Arrays.asList(new PatientResponseDTO(), new PatientResponseDTO());
        when(patientService.findAll()).thenReturn(patientResponseDTOS);

        ResponseEntity<List<PatientResponseDTO>> responseEntity = patientController.findAll();

        assertEquals(200, responseEntity.getStatusCodeValue());
        assertEquals(patientResponseDTOS, responseEntity.getBody());
    }

    @Test
    public void testCreatePatient() {
        PatientRequestDTO requestDTO = new PatientRequestDTO();
        PatientResponseDTO responseDTO = new PatientResponseDTO();
        when(patientService.createPatient(any(PatientRequestDTO.class))).thenReturn(responseDTO);

        ResponseEntity<PatientResponseDTO> responseEntity = patientController.createPatient(requestDTO);

        assertEquals(200, responseEntity.getStatusCodeValue());
        assertEquals(responseDTO, responseEntity.getBody());
    }

    @Test
    public void testUpdatePatient() {
        UUID uuid = UUID.randomUUID();
        PatientRequestDTO requestDTO = new PatientRequestDTO();
        PatientResponseDTO responseDTO = new PatientResponseDTO();
        when(patientService.updatePatient(any(UUID.class), any(PatientRequestDTO.class))).thenReturn(responseDTO);

        ResponseEntity<PatientResponseDTO> responseEntity = patientController.updatePatient(uuid, requestDTO);

        assertEquals(200, responseEntity.getStatusCodeValue());
        assertEquals(responseDTO, responseEntity.getBody());
    }

    @Test
    public void testDeletePatient() {
        UUID uuid = UUID.randomUUID();
        doNothing().when(patientService).deletePatient(any(UUID.class));

        ResponseEntity<Void> responseEntity = patientController.deletePatient(uuid);

        assertEquals(204, responseEntity.getStatusCodeValue());
    }
}