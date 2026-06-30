package com.ccs3402.studentregistration.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();

        if (uri.equals("/login")
                || uri.equals("/doLogin")
                || uri.startsWith("/css/")
                || uri.startsWith("/images/")
                || uri.startsWith("/js/")
                || uri.startsWith("/error")) {
            return true;
        }

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loginUser") == null) {
            response.sendRedirect("/login");
            return false;
        }

        String role = String.valueOf(session.getAttribute("loginRole"));
        if ("Operator".equals(role)) {
            if (uri.startsWith("/add") || uri.startsWith("/save") || uri.startsWith("/edit") || uri.startsWith("/update") || uri.startsWith("/delete")) {
                response.sendRedirect("/home?denied=true");
                return false;
            }
        }

        return true;
    }
}
