package org.example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.PushBuilder;

import java.io.IOException;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        // Create PushBuilder
        PushBuilder pushBuilder =
                request.newPushBuilder();

        // Check if HTTP/2 push is available
        if (pushBuilder != null) {

            // Push CSS
            pushBuilder
                    .path("/css/styles.css")
                    .push();

            // Push JavaScript
            pushBuilder
                    .path("/js/app.js")
                    .push();

            // Push image
            pushBuilder
                    .path("/MyApp/images/logo.png")
                    .push();
        }

        // Send homepage response
        response.setContentType("text/html");

        response.getWriter().println("""
            <!DOCTYPE html>
            <html>
            <head>
                <title>Server Push Example</title>
                <link rel="stylesheet"
                      href="/css/styles.css">
                <script src="/js/app.js"></script>
            </head>
            <body>
                <h1>Welcome to My Website</h1>
                <img src="/MyApp/images/logo.png">
            </body>
            </html>
            """);
    }
}
