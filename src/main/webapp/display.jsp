<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.giet.Person" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Person List</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f4f4; padding: 20px; }
        .container { max-width: 900px; margin: auto; background: white; padding: 20px; border-radius: 10px; box-shadow: 0 0 10px gray; }
        h2 { text-align: center; color: #007bff; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: center; }
        th { background: #007bff; color: white; }
        tr:nth-child(even) { background: #f9f9f9; }
        .actions a { margin: 0 5px; text-decoration: none; font-size: 18px; }
        .add-btn { display: inline-block; margin-bottom: 15px; background: #28a745; color: white; padding: 10px 15px; border-radius: 5px; text-decoration: none; }
        .add-btn:hover { background: #218838; }
        .edit { color: #ffc107; }
        .delete { color: #dc3545; }
    </style>
</head>
<body>
    <div class="container">
        <h2>Registered Persons</h2>

        <!-- Add Button -->
        <a href="registration.jsp" class="add-btn">➕ Add Person</a>

        <%
            List<Person> persons = (List<Person>) request.getAttribute("persons");
            if (persons != null && !persons.isEmpty()) {
        %>
        <table>
            <tr>
                <th>SL</th>
                <th>Name</th>
                <th>Age</th>
                <th>Address</th>
                <th>Email</th>
                <th>Phone</th>
                <th>Gender</th>
                <th>Actions</th>
            </tr>
            <%
                for (Person p : persons) {
            %>
            <tr>
                <td><%= p.getSl() %></td>
                <td><%= p.getName() %></td>
                <td><%= p.getAge() %></td>
                <td><%= p.getAddress() %></td>
                <td><%= p.getEmail() %></td>
                <td><%= p.getPhone() %></td>
                <td><%= p.getGender() %></td>
                <td class="actions">
                    <a href="update.jsp?sl=<%= p.getSl() %>" class="edit">✏️</a>
                    <a href="DeletePersonServlet?sl=<%= p.getSl() %>" class="delete" onclick="return confirm('Are you sure to delete this record?');">🗑️</a>
                </td>
            </tr>
            <% } %>
        </table>
        <% } else { %>
            <p style="text-align:center; color:red;">No records found!</p>
        <% } %>
    </div>
</body>
</html>
