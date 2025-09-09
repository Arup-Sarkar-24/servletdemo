<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.giet.Person" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Person Details</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f4f4; display: flex; justify-content: center; align-items: center; height: 90vh; }
        .card { background: white; padding: 20px; border-radius: 10px; box-shadow: 0 0 10px gray; width: 400px; }
        h2 { text-align: center; color: #007bff; }
        table { width: 100%; border-collapse: collapse; }
        td { padding: 10px; border-bottom: 1px solid #ddd; }
        .btn { display: block; margin-top: 20px; text-align: center; background: #007bff; color: white; padding: 10px; border-radius: 5px; text-decoration: none; }
        .btn:hover { background: #0056b3; }
    </style>
</head>
<body>
    <div class="card">
        <h2>Person Registered Successfully</h2>
        <%
            Person person = (Person) request.getAttribute("person");
            if (person != null) {
        %>
        <table>
            <tr><td><b>Name:</b></td><td><%= person.getName() %></td></tr>
            <tr><td><b>Age:</b></td><td><%= person.getAge() %></td></tr>
            <tr><td><b>Address:</b></td><td><%= person.getAddress() %></td></tr>
            <tr><td><b>Email:</b></td><td><%= person.getEmail() %></td></tr>
            <tr><td><b>Phone:</b></td><td><%= person.getPhone() %></td></tr>
            <tr><td><b>Gender:</b></td><td><%= person.getGender() %></td></tr>
        </table>
        <% } else { %>
            <p style="color:red; text-align:center;">No person data found!</p>
        <% } %>

        <a href="registration.jsp" class="btn">Register Another Person</a>
    </div>
</body>
</html>
