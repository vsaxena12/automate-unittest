package com.automate.unittest;

import com.automate.unittest.dao.PatientDAOInterface;
import com.automate.unittest.service.PatientService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class HealthMonitorApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(HealthMonitorApplication.class, args);

		// Get the bean from context
		HealthMonitorApplication app = context.getBean(HealthMonitorApplication.class);
		//app.createPatient(patientEntity);
	}

	@Bean
	public CommandLineRunner init(PatientDAOInterface patientDAO) {
		return args -> {
			createPatient(patientDAO); // or any other startup logic
		};
	}

	public void createPatient(PatientDAOInterface patientDAOInterface) {
		PatientService patientService = new PatientService(patientDAOInterface);
		System.out.print("Find All: "+patientService.findAll());
	}
}