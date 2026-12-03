package org.example.filters;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

// Protect all URLs under /student/* (adjust this pattern to match your protected pages)

public class StudentAuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        // 1. Get existing session without creating a new one
        HttpSession session = httpRequest.getSession(false);

        // 2. Check if session exists and read the "role" attribute
        String role = (session != null) ? (String) session.getAttribute("role") : null;

        // 3. Verify if the role is "student"
        if ("student".equalsIgnoreCase(role)) {
            // Authorized: allow request to proceed
            chain.doFilter(request, response);
        } else {
            // Unauthorized: forward request to unauthorized.jsp
            RequestDispatcher dispatcher = httpRequest.getRequestDispatcher("/WEB-INF/views/unauthorized.jsp");
            dispatcher.forward(httpRequest, httpResponse);
        }
    }
}

