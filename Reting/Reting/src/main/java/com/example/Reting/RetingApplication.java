package com.example.Reting;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

@SpringBootApplication
@EnableEurekaClient
public class RetingApplication {

	public static void main(String[] args) {
		SpringApplication.run(RetingApplication.class, args);
	}

}
