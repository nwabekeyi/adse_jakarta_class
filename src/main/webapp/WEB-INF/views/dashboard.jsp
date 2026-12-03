<%@ page
        language="java"
        contentType="text/html; charset=UTF-8"
        pageEncoding="UTF-8"
        import="java.util.Date, java.util.ArrayList"
        session="true"
        errorPage="errorPage.jsp"
        trimDirectiveWhitespaces="true"
%>

<!DOCTYPE html>
<html>
    <head>
        <title>Student Dashboard</title>
    </head>
    <body>
    <%@ include file="header.jsp" %>
        <h1>Student Dashboard</h1>

        <p><%= new Date()%></p>

    <h2>Welcome, <%= session.getAttribute("username")%></h2>
        <h2>Hacked, <%= session.getAttribute("password")%></h2>

    <p>Student ID: ${requestScope.studentId}</p>

<%--    scriptlet--%>
    <%
        String course = "English";
        int age = 25;

        out.println("Course: " + course + "\n");

    %>

    declaration tag
    <%!
        String SchoolName = "Aptech";
        int studentCount = 100;

        public int allStudentCount(){
         return  studentCount;
        }
    %>
    <p>School name: <%= SchoolName%></p>

    <p>Total students: <%= allStudentCount()%></p>

    <p>Age: <%= age%></p>

    <p>Role: ${requestScope.role}</p>
    <%@ include file="footer.jsp" %>
    </body>
</html>