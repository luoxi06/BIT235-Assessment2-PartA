/*
 * Huang Chenhang - s1580550
 * BIT235 Assessment 2, Part A
 *
 * Starting point of the app. main() boots Spring Boot, which starts the
 * embedded Tomcat server on port 8080 and creates the controllers,
 * service and repository objects in this package.
 */
package com.mpoly.wiki;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of the wiki administrator login application.
 */
@SpringBootApplication
public class WikiAdminLoginApplication {

    public static void main(String[] args) {
        // Hand control to Spring Boot. It does not return until the app is stopped.
        SpringApplication.run(WikiAdminLoginApplication.class, args);
    }
}
