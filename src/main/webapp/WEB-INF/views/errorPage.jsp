<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
    <title>Error Page</title>
    <style>
        body { font-family: Arial, sans-serif; text-align: center; margin-top: 50px; }
        .error-box { display: inline-block; padding: 20px; border: 1px solid #e0e0e0; border-radius: 5px; background: #fafafa; }
        h1 { color: #d9534f; }
    </style>
</head>
<body>
<div class="error-box">
    <h1>Oops! Something went wrong.</h1>
    <p><strong>Status Code:</strong> <%= response.getStatus() %></p>

    <% if (exception != null) { %>
    <p><strong>Error Details:</strong> <%= exception.getMessage() %></p>
    <% } %>

    <p><a href="../../index.html">Return to Home Page</a></p>
</div>
</body>
</html>
