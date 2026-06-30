package com.ccs3402.studentregistration.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        if (session.getAttribute("loginUser") != null) {
            return "redirect:/home";
        }
        return "login";
    }

    @PostMapping("/doLogin")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session,
                          Model model) {
        username = username == null ? "" : username.trim();
        password = password == null ? "" : password.trim();

        if ("123456".equals(password)) {
            if ("admin".equalsIgnoreCase(username)) {
                session.setAttribute("loginUser", "admin");
                session.setAttribute("loginRole", "Administrator");
                session.setAttribute("displayName", "Drone System Administrator");
                return "redirect:/home";
            }
            if ("dispatcher".equalsIgnoreCase(username) || "staff".equalsIgnoreCase(username)) {
                session.setAttribute("loginUser", username.toLowerCase());
                session.setAttribute("loginRole", "Dispatcher");
                session.setAttribute("displayName", "Delivery Dispatcher");
                return "redirect:/home";
            }
            if ("operator".equalsIgnoreCase(username)) {
                session.setAttribute("loginUser", "operator");
                session.setAttribute("loginRole", "Operator");
                session.setAttribute("displayName", "Drone Operator");
                return "redirect:/home";
            }
        }

        model.addAttribute("error", "Invalid username or password. Try admin / 123456.");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?logout";
    }
}
