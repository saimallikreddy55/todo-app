package com.todoapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan
// It tells Spring to: scan this package, auto-configure libraries, and start the server
@SpringBootApplication
public class TodoAppApplication {

	public static void main(String[] args) {
		// This launches the embedded Tomcat server and starts the application
		SpringApplication.run(TodoAppApplication.class, args);
	}
}