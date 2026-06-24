package com.ejemplo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.ejemplo.singleton")
public class SingletonApplication {
    public static void main(String[] args) {
        SpringApplication.run(SingletonApplication.class, args);
    }
}