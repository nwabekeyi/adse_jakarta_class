
package org.example;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        // Retrieve existing session
        HttpSession session = request.getSession(false);

        // Check if user has a session
        if (session == null
                || session.getAttribute("username") == null) {

            response.sendRedirect("index.html");
            return;
        }

        // Retrieve session information
        String username =
                (String) session.getAttribute("username");

        Integer studentId =
                (Integer) session.getAttribute("studentId");

        String role =
                (String) session.getAttribute("role");


        //set values in request
        request.setAttribute("username", username);
        request.setAttribute("studentId", studentId);
        request.setAttribute("role", role);


        //dispatch to dashboard jsp
        RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/views/dashboard.jsp");

        dispatcher.forward(request, response);

    }
}
