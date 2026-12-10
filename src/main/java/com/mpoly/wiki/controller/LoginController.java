/*
 * BIT235 Object Oriented Programming - Assessment 2, Part A (Wiki Administrator Login)
 * Student Name : Huang Chenhang
 * Student ID   : s1580550
 * File         : LoginController.java
 * Purpose      : Controller (the "C" in MVC). Handles the HTTP requests for the login page,
 *                validates the submitted form by delegating to the service layer, and chooses which
 *                View is shown next.
 */
package com.mpoly.wiki.controller;

import com.mpoly.wiki.exception.InvalidCredentialsException;
import com.mpoly.wiki.model.Admin;
import com.mpoly.wiki.model.LoginForm;
import com.mpoly.wiki.service.AdminService;
import com.mpoly.wiki.util.SessionKeys;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Serves the login screen and processes the credentials it submits.
 *
 * <p>Responsibilities are deliberately narrow: read the request, call the service, pick a view or
 * a redirect. All authentication rules live in {@link AdminService}, which keeps this class easy to
 * read and easy to explain.</p>
 */
@Controller
public class LoginController {

    /** Name of the model attribute that backs the Thymeleaf form ({@code th:object}). */
    private static final String LOGIN_FORM_ATTRIBUTE = "loginForm";

    /** Name of the model attribute holding the red error text shown above the Login button. */
    private static final String ERROR_ATTRIBUTE = "errorMessage";

    /** Name of the model attribute holding the neutral (blue) information text. */
    private static final String INFO_ATTRIBUTE = "infoMessage";

    /** Logical view name of the login page; Thymeleaf resolves it to templates/login.html. */
    private static final String LOGIN_VIEW = "login";

    /** The business service this controller depends on. */
    private final AdminService adminService;

    /**
     * Constructor injection of the service. Spring passes the {@code AdminServiceImpl} bean in.
     *
     * @param adminService the service that decides whether a login attempt is acceptable
     */
    public LoginController(AdminService adminService) {
        this.adminService = adminService;
    }

    /**
     * Shows the empty login form.
     *
     * <p>Mapped to both {@code "/"} and {@code "/login"} so that opening
     * {@code http://localhost:8080} takes the marker straight to the login screen.</p>
     *
     * @param logout   true when the user has just clicked "Log out"; shows a confirmation message
     * @param session  the current HTTP session (needed so we can clear any stale login state)
     * @param model    the model that is handed to the View
     * @return the logical name of the login view
     */
    @GetMapping({"/", "/login"})
    public String showLoginPage(@RequestParam(name = "logout", required = false) String logout,
                                HttpSession session,
                                Model model) {

        // If the user previously logged in and is now back on this page, forget the old login so
        // the session never keeps an administrator signed in by accident.
        session.removeAttribute(SessionKeys.LOGGED_IN_ADMIN);

        // Always provide an empty form object: th:object="${loginForm}" needs one to exist.
        model.addAttribute(LOGIN_FORM_ATTRIBUTE, new LoginForm());

        // "logout" is only present in the URL when the user pressed the Log out button.
        if (logout != null) {
            model.addAttribute(INFO_ATTRIBUTE, "You have been logged out successfully.");
        }

        // Render templates/login.html.
        return LOGIN_VIEW;
    }

    /**
     * Handles the form submission from the login screen.
     *
     * <p>{@code @ModelAttribute} asks Spring MVC to create a {@link LoginForm} and copy the
     * submitted request parameters ({@code username}, {@code password}) into it using the setters -
     * this is the form-handling part of the MVC data flow.</p>
     *
     * <p>On success the method follows the <em>Post/Redirect/Get</em> pattern: it stores the admin
     * in the session and answers with a redirect, so pressing F5 on the welcome page does not
     * re-submit the password.</p>
     *
     * @param loginForm the bound form values
     * @param request   the HTTP request, used to renew the session id after a successful login
     * @param session   the HTTP session in which a successful login is remembered
     * @param model     the model used when the page has to be re-rendered with an error
     * @return a redirect to the welcome page, or the login view again when the attempt failed
     */
    @PostMapping("/login")
    public String processLogin(@ModelAttribute(LOGIN_FORM_ATTRIBUTE) LoginForm loginForm,
                               HttpServletRequest request,
                               HttpSession session,
                               Model model) {
        try {
            // Delegate the actual checking to the service layer - the controller never compares
            // passwords itself.
            Admin admin = adminService.authenticate(loginForm.getUsername(), loginForm.getPassword());

            // Security hardening: give the user a brand-new session id now that the login succeeded
            // ("session fixation" protection). An attacker who planted a known session id before
            // the login can no longer reuse it, because the old id is thrown away here.
            request.changeSessionId();

            // Remember who is logged in for the rest of the session.
            session.setAttribute(SessionKeys.LOGGED_IN_ADMIN, admin);

            // Redirect (not forward) to the welcome page; this is the PRG pattern.
            return "redirect:/welcome";

        } catch (InvalidCredentialsException exception) {
            // The service rejected the attempt: show its message and let the user try again.
            model.addAttribute(ERROR_ATTRIBUTE, exception.getMessage());

            // Keep the typed username so the user does not have to retype it, but never echo the
            // password back into the page.
            LoginForm redisplayedForm = new LoginForm(loginForm.getUsername(), "");
            model.addAttribute(LOGIN_FORM_ATTRIBUTE, redisplayedForm);

            // Re-render templates/login.html with the error message visible.
            return LOGIN_VIEW;
        }
    }
}
