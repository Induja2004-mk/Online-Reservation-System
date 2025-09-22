<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Register - Reservation System</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
    <h2>User Registration</h2>
    <form action="RegistrationServlet" method="post">
        <label>Username:</label>
        <input type="text" name="username" required><br><br>
        <label>Password:</label>
        <input type="password" name="password" required><br><br>
        <input type="submit" value="Register">
    </form>
    <br>
    <a href="index.jsp">Back to Login</a>
</body>
</html>
