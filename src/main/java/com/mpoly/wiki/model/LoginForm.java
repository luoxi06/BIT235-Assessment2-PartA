/*
 * BIT235 Object Oriented Programming - Assessment 2, Part A (Wiki Administrator Login)
 * Student Name : Huang Chenhang
 * Student ID   : s1580550
 * File         : LoginForm.java
 * Purpose      : Form-backing object ("command object") that carries the two values submitted by
 *                the login page from the View back to the Controller.
 */
package com.mpoly.wiki.model;

/**
 * Holds the username and password that the web client submits from the login screen.
 *
 * <p>Spring MVC needs a JavaBean with a no-argument constructor and public getters/setters so that
 * it can create an instance and fill it in automatically from the HTTP request parameters. That
 * automatic filling is called <em>data binding</em> and it is why this class exists instead of the
 * controller simply accepting two {@code @RequestParam} strings: the same object is also put back
 * into the model so the View can re-display what the user typed after a failed attempt.</p>
 */
public class LoginForm {

    /** Text typed into the "Username" text box. */
    private String username;

    /** Text typed into the "Password" password box. */
    private String password;

    /**
     * No-argument constructor required by the Spring data binder.
     */
    public LoginForm() {
        // Intentionally empty: Spring creates the object first and calls the setters afterwards.
    }

    /**
     * Convenience constructor used by the tests.
     *
     * @param username the login name to pre-fill
     * @param password the password to pre-fill
     */
    public LoginForm(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /** @return the submitted username, or {@code null} when the field was not sent. */
    public String getUsername() {
        return username;
    }

    /**
     * Called by Spring MVC while binding the request parameters.
     *
     * @param username the value submitted in the "username" request parameter
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /** @return the submitted password, or {@code null} when the field was not sent. */
    public String getPassword() {
        return password;
    }

    /**
     * Called by Spring MVC while binding the request parameters.
     *
     * @param password the value submitted in the "password" request parameter
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Debug-friendly description; the password is masked so it never appears in a log file.
     *
     * @return the username plus a masked password
     */
    @Override
    public String toString() {
        // Ternary operator: if a password was supplied, show "****"; otherwise show "null".
        String maskedPassword = (password == null) ? "null" : "****";
        return "LoginForm{username='" + username + "', password=" + maskedPassword + "}";
    }
}
