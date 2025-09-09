<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Registration Form</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f4f4; display: flex; justify-content: center; align-items: center; height: 90vh; }
        form { background: white; padding: 20px; border-radius: 10px; box-shadow: 0 0 10px gray; width: 420px; }
        h2 { text-align: center; margin-bottom: 20px; }
        table { width: 100%; }
        td { padding: 10px 5px; }
        input, select { width: 95%; padding: 8px; border-radius: 5px; border: 1px solid #ccc; }
        .btn { background: #007bff; color: white; border: none; cursor: pointer; padding: 10px; width: 100%; border-radius: 5px; font-size: 16px; }
        .btn:hover { background: #0056b3; }
        .error { color: red; text-align: center; }
    </style>
</head>
<body>
    <div class="registrationform">
        <h2>Registration Form</h2>

        <!-- Show error if present -->
        <%
            String error = request.getParameter("error");
            if (error != null) {
        %>
            <p class="error"><%= error %></p>
        <% } %>

        <form action="AddPersonServlet" method="post">
            <table>
                <tr>
                    <td><label for="name">Name:</label></td>
                    <td><input type="text" name="name" id="name"></td>
                </tr>
                <tr>
                    <td><label for="age">Age:</label></td>
                    <td><input type="number" name="age" id="age"></td>
                </tr>
                <tr>
                    <td><label for="address">Address:</label></td>
                    <td><input type="text" name="address" id="address"></td>
                </tr>
                <tr>
                    <td><label for="email">Email:</label></td>
                    <td><input type="email" name="email" id="email"></td>
                </tr>
                <tr>
                    <td><label for="phone">Mobile No:</label></td>
                    <td><input type="text" name="phone" id="phone"></td>
                </tr>
                <tr>
                    <td><label for="gender">Gender:</label></td>
                    <td>
                    <select name="gender" id="gender">
                <option value="Male">Male</option>
                <option value="Female">Female</option>
                <option name="gender" value="Other"> Other</option>
            </select>
                        
                    </td>
                </tr>
                <tr>
                    <td colspan="2">
                        <input type="submit" class="btn" value="Submit">
                    </td>
                </tr>
            </table>
        </form>
    </div>
</body>
</html>
