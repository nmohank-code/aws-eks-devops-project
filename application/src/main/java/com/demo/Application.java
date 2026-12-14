package com.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    // Deliberate SonarQube test: identical expressions
    public void testSonarRule() {
        int number = 10;

        if (number == number) {
            System.out.println("Testing SonarQube");
        }
    }
}
