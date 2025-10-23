package com.falkenberg.family_guy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@SpringBootApplication
public class FamilyGuyApplication {

	public static void main(String[] args) {
		SpringApplication.run(FamilyGuyApplication.class, args);
	}

}
