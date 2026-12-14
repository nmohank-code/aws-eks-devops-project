package com.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

    private String unusedValue; // Deliberate code-quality issue

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
