/*
 * Huang Chenhang - s1580550
 * BIT235 Assessment 2, Part A
 *
 * Small object that holds what the login form sends back: a username and a
 * password. Spring fills it in from the request, and the page reads it again
 * when the form has to be shown a second time after a failed attempt.
 */
package com.mpoly.wiki.model;

/**
 * Form-backing object for the login screen.
 */
public class LoginForm {

    // Text typed into the Username box.
    private String username;

    // Text typed into the Password box.
    private String password;

    // Spring needs an empty constructor so it can create the object first
    // and call the setters afterwards.
    public LoginForm() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
