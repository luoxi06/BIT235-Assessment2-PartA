/*
 * BIT235 Object Oriented Programming - Assessment 2, Part A (Wiki Administrator Login)
 * Student Name : Huang Chenhang
 * Student ID   : s1580550
 * File         : WelcomeController.java
 * Purpose      : Controller for the page shown after a successful login, plus the logout action.
 *                It also protects the page from being opened by a visitor who is not logged in.
 */
package com.mpoly.wiki.controller;

import com.mpoly.wiki.model.Admin;
import com.mpoly.wiki.util.SessionKeys;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Shows the welcome message to an authenticated administrator.
 *
 * <p>Part A has no database and no Spring Security, so the session attribute set by
 * {@code LoginController} is the single source of truth for "is this user logged in?". Checking it
 * here is a simple, easily explained guard for the protected page.</p>
 */
@Controller
public class WelcomeController {

    /** Name of the model attribute the welcome template displays. */
    private static final String ADMIN_ATTRIBUTE = "admin";

    /** Logical view name of the welcome page; Thymeleaf resolves it to templates/welcome.html. */
    private static final String WELCOME_VIEW = "welcome";

    /**
     * Displays the welcome page for the logged-in administrator.
     *
     * @param session the HTTP session holding the login state
     * @param model   the model handed to the View
     * @return the welcome view, or a redirect to the login page when nobody is logged in
     */
    @GetMapping("/welcome")
    public String showWelcomePage(HttpSession session, Model model) {

        // Read the attribute that LoginController stored after a successful login.
        Object sessionValue = session.getAttribute(SessionKeys.LOGGED_IN_ADMIN);

        // Pattern matching keeps the cast safe: if the attribute is missing or of another type the
        // user is simply treated as a guest.
        if (!(sessionValue instanceof Admin admin)) {
            // Not authenticated - send the visitor back to the login screen instead of showing
            // protected content. Redirecting avoids exposing the welcome URL as a "valid" page.
            return "redirect:/login";
        }

        // Make the administrator available to the template so it can say "Welcome, <name>".
        model.addAttribute(ADMIN_ATTRIBUTE, admin);

        // Render templates/welcome.html.
        return WELCOME_VIEW;
    }

    /**
     * Logs the administrator out by destroying the session.
     *
     * <p>Logout is a state-changing operation, so it is mapped to {@code POST} rather than
     * {@code GET}: a link could be triggered accidentally by a browser prefetch, a form cannot.</p>
     *
     * @param session the session to invalidate
     * @return a redirect back to the login page with a confirmation message
     */
    @PostMapping("/logout")
    public String logout(HttpSession session) {
        // invalidate() throws away every attribute in the session - the login is completely gone.
        session.invalidate();

        // The "logout" query parameter tells the login page to show the confirmation message.
        return "redirect:/login?logout";
    }
}
