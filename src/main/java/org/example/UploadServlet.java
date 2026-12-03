package org.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.nio.file.Paths;

@WebServlet("/upload")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 5 * 1024 * 1024,
        maxRequestSize = 10 * 1024 * 1024
)
public class UploadServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        // Retrieve the uploaded file
        Part filePart = request.getPart("myFile");

        // Get the original filename
        String fileName = Paths.get(
                filePart.getSubmittedFileName()
        ).getFileName().toString();

        // Get the upload directory
        String uploadPath = "/home/nwabekeyi/test-project/src/main/java/uploads";

        System.out.println(getServletContext().getRealPath(""));

        // Create the directory if necessary
        java.io.File uploadDir =
                new java.io.File(uploadPath);

        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        // Save the uploaded file
        filePart.write(uploadPath + "/" + fileName);

        // Send response
        response.setContentType("text/html");

        response.getWriter().println(
                "<h2>File uploaded successfully!</h2>"
        );

        response.getWriter().println(
                "<p>Filename: " + fileName + "</p>"
        );
    }
}
