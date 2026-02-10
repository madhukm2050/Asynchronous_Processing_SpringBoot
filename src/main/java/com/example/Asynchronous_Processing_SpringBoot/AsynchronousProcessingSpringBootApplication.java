package com.example.Asynchronous_Processing_SpringBoot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class AsynchronousProcessingSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(AsynchronousProcessingSpringBootApplication.class, args);
	}

}
