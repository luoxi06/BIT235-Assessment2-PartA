/*
 * BIT235 Object Oriented Programming - Assessment 2, Part A (Wiki Administrator Login)
 * Student Name : Huang Chenhang
 * Student ID   : s1580550
 * File         : WikiAdminLoginApplication.java
 * Purpose      : The entry point of the Spring Boot application. Running this class's main()
 *                method starts an embedded Tomcat server, scans this package for Spring
 *                components (@Controller, @Service, @Repository) and wires them together.
 */
package com.mpoly.wiki;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Starting point of the Wiki administrator login web application.
 *
 * <p>Annotating the class with {@code @SpringBootApplication} is a short way of asking for three
 * things at once:</p>
 * <ol>
 *     <li>{@code @Configuration} - this class may declare beans (objects Spring manages);</li>
 *     <li>{@code @EnableAutoConfiguration} - configure Spring MVC, Thymeleaf and Tomcat for us;</li>
 *     <li>{@code @ComponentScan} - look in this package and every sub-package for classes marked
 *         with {@code @Controller}, {@code @Service} or {@code @Repository} and create instances
 *         of them.</li>
 * </ol>
 */
@SpringBootApplication
public class WikiAdminLoginApplication {

    /**
     * Application entry point; executed by the JVM when the program starts.
     *
     * @param args optional command line arguments (we do not use any here)
     */
    public static void main(String[] args) {
        // Boot up the Spring application context, start Tomcat on port 8080 and keep running
        // until the user stops the program (Ctrl + C in the console).
        SpringApplication.run(WikiAdminLoginApplication.class, args);
    }
}
