/*
 * Huang Chenhang - s1580550
 * BIT235 Assessment 2, Part A
 *
 * Controller for the page shown after logging in, and for logging out. Part A
 * has no Spring Security, so this class checks the session itself to make sure
 * only a logged-in admin can open the welcome page.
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
 * Shows the welcome message and handles logout.
 */
@Controller
public class WelcomeController {

    // Name of the model attribute the page displays.
    private static final String ADMIN = "admin";

    // Thymeleaf view name; resolved to templates/welcome.html.
    private static final String WELCOME_VIEW = "welcome";

    /**
     * Shows the welcome page to a logged-in admin.
     *
     * @param session holds the login state
     * @param model   values handed to the page
     * @return the welcome view, or a redirect to the login page for a guest
     */
    @GetMapping("/welcome")
    public String showWelcomePage(HttpSession session, Model model) {

        // The login controller put the account here. If it is missing, the visitor
        // never logged in.
        Object stored = session.getAttribute(SessionKeys.LOGGED_IN_ADMIN);

        // instanceof also does the cast, so there is no unsafe cast to write.
        if (!(stored instanceof Admin admin)) {
            return "redirect:/login";
        }

        // Hand the account to the page so it can print the name.
        model.addAttribute(ADMIN, admin);

        return WELCOME_VIEW;
    }

    /**
     * Logs the admin out by throwing the whole session away.
     *
     * <p>Mapped to POST because logging out changes state, and a plain link could
     * be triggered by accident.</p>
     *
     * @param session the session to destroy
     * @return a redirect to the login page with a confirmation message
     */
    @PostMapping("/logout")
    public String logout(HttpSession session) {
        // Everything stored in the session is gone, including the login.
        session.invalidate();

        // The page shows the "logged out" message when it sees this parameter.
        return "redirect:/login?logout";
    }
}
