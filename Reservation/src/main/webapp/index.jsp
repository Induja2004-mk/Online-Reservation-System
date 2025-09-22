<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Reservation System</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body class="ind">
    <h2>Login</h2>
    <form action="LoginServlet" method="post">
        <label>Username:</label>
        <input type="text" name="username" required><br><br>
        <label>Password:</label>
        <input type="password" name="password" required><br><br>
        <input type="submit" value="Login">
        <p>New user? <a href="registration.jsp">Register here</a></p>
        
    </form>
</body>
</html>
