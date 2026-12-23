package com.popflow.popflow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PopflowApplication {

	public static void main(String[] args) {
		SpringApplication.run(PopflowApplication.class, args);
	}

}