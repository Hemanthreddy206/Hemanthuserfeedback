package com.example.userfeedback;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.userfeedback")
public class UserfeedBackApplication {
	public static void main(String[] args) {
		SpringApplication.run(UserfeedBackApplication.class, args);
	}
}
