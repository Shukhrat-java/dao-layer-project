package com.example.daoproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DaoProjectApplication {
    public static void main(String[] args) {
        SpringApplication.run(DaoProjectApplication.class, args);
        System.out.println("The application is running! Available at http://localhost:8080");
        System.out.println("H2 Console: http://localhost:8080/h2-console");
        System.out.println("JDBC URL: jdbc:h2:mem:testdb");
        System.out.println("Login: sa, Password:");
    }
}