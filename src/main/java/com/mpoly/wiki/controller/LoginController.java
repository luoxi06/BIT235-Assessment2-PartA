/*
 * Huang Chenhang - s1580550
 * BIT235 Assessment 2, Part A
 *
 * Controller for the login page. It shows the form, takes the submitted
 * username and password, asks the service to check them, and then decides
 * whether to send the user to the welcome page or show the form again with an
 * error.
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
 * Handles the login screen and the form it posts.
 */
@Controller
public class LoginController {

    // Name used for the form object in the model, so the page can use th:object.
    private static final String LOGIN_FORM = "loginForm";

    // Name of the model attribute that holds the red error text.
    private static final String ERROR_MESSAGE = "errorMessage";

    // Name of the model attribute that holds the neutral message.
    private static final String INFO_MESSAGE = "infoMessage";

    // Thymeleaf view name; resolved to templates/login.html.
    private static final String LOGIN_VIEW = "login";

    private final AdminService adminService;

    // Spring passes in the service bean, so no new AdminServiceImpl() here.
    public LoginController(AdminService adminService) {
        this.adminService = adminService;
    }

    /**
     * Shows the empty login form.
     *
     * @param logout      present in the URL after the user logged out
     * @param session     used to clear any old login state
     * @param model       values handed to the page
     * @return the login view
     */
    @GetMapping({"/", "/login"})
    public String showLoginPage(@RequestParam(name = "logout", required = false) String logout,
                                HttpSession session,
                                Model model) {

        // Visiting the login page means nobody should still be signed in.
        session.removeAttribute(SessionKeys.LOGGED_IN_ADMIN);

        // The page needs an object to bind to, even when nothing was typed yet.
        model.addAttribute(LOGIN_FORM, new LoginForm());

        // Only shown when the URL has ?logout in it.
        if (logout != null) {
            model.addAttribute(INFO_MESSAGE, "You have been logged out successfully.");
        }

        return LOGIN_VIEW;
    }

    /**
     * Checks the submitted credentials.
     *
     * @param loginForm the username and password from the form
     * @param request   used to give the user a new session id after logging in
     * @param session   stores the account that is now signed in
     * @param model     values handed back to the page when the attempt fails
     * @return a redirect to the welcome page, or the login view again on failure
     */
    @PostMapping("/login")
    public String processLogin(@ModelAttribute(LOGIN_FORM) LoginForm loginForm,
                               HttpServletRequest request,
                               HttpSession session,
                               Model model) {
        try {
            // The service decides whether these credentials are acceptable.
            Admin admin = adminService.authenticate(loginForm.getUsername(), loginForm.getPassword());

            // New session id once the login succeeds, so an id captured before the
            // login cannot be reused.
            request.changeSessionId();

            // Remember who is logged in for the rest of the visit.
            session.setAttribute(SessionKeys.LOGGED_IN_ADMIN, admin);

            // Redirect instead of showing the page, so F5 does not resend the password.
            return "redirect:/welcome";

        } catch (InvalidCredentialsException e) {
            // Show the message from the service in the red box.
            model.addAttribute(ERROR_MESSAGE, e.getMessage());

            // Keep the username so it does not have to be typed again, but never
            // send the password back to the browser.
            LoginForm again = new LoginForm();
            again.setUsername(loginForm.getUsername());
            again.setPassword("");
            model.addAttribute(LOGIN_FORM, again);

            // Same page, now with the error visible.
            return LOGIN_VIEW;
        }
    }
}
