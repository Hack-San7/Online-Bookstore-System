package com.sloanfinger.csci4050e;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = { SecurityAutoConfiguration.class })
public class CSCI4050EApplication {

	public static void main(String[] args) {
		SpringApplication.run(CSCI4050EApplication.class, args);
		System.out.println("Application started.");
	}

}
