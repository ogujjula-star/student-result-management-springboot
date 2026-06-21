package com.sridhar.srms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Student Result Management System.
 *
 * A Spring Boot REST application that lets an administrator manage student
 * marks and CGPA, and lets students look up their result by roll number.
 */
@SpringBootApplication
public class StudentResultManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentResultManagementApplication.class, args);
    }
}
