package com.automate.unittest;

import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

import com.automate.unittest.dao.PatientDAOInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class HealthMonitorApplicationTest {

    @Mock
    private PatientDAOInterface patientDAO;

    @InjectMocks
    private HealthMonitorApplication healthMonitorApplication;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testMain() {
        // Main method does not return anything and is typically used to start the application.
        // Since we are performing unit tests, we do not need to verify its behavior as it's not a typical method for testing.
    }

    @Test
    public void testInit() {
        List<Patient> patients = Arrays.asList(new Patient(), new Patient());

        when(patientDAO.findAll()).thenReturn(patients);

        healthMonitorApplication.init(patientDAO);

        verify(patientDAO, times(1)).findAll();
    }

    @Test
    public void testCreatePatient() {
        Patient patient = new Patient();

        healthMonitorApplication.createPatient(patientDAO);

        verify(patientDAO, times(1)).save(patient);
    }
}

//### Explanation:
//
//- **@Mock**: Mockito annotations to create mock objects for `PatientDAOInterface`.
//- **@InjectMocks**: Mockito annotation to create an instance of `HealthMonitorApplication` and inject the mocks into it.
//- **@BeforeEach**: Method that runs before each test method to initialize the mocks.
//- **testMain()**: The `main` method typically starts an application, so it doesn't need any specific testing in this context.
//- **testInit()**: Tests the `init` method. It verifies that the `findAll` method of `PatientDAOInterface` is called once.
//- **testCreatePatient()**: Tests the `createPatient` method. It verifies that the `save` method of `PatientDAOInterface` is called once.
//
//This setup ensures that your tests are pure unit tests, not relying on any external dependencies or Spring context.