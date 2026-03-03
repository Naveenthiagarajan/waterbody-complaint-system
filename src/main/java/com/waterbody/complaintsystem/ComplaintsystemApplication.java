package com.waterbody.complaintsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@EnableScheduling
@EnableMethodSecurity
@SpringBootApplication
public class ComplaintsystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(ComplaintsystemApplication.class, args);
	}

}
