// Name: Huang Chenhang
// Student ID: s1580550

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
