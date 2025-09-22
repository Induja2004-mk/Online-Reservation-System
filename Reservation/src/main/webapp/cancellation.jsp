<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    // Use implicit session object
    if (session == null || session.getAttribute("user_id") == null) {
        response.sendRedirect("index.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Cancel Ticket - Reservation System</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
    <h2>Cancel Ticket</h2>
    <form action="CancellationServlet" method="post">
        <label>PNR Number:</label>
        <input type="text" name="pnr_number" required><br><br>
        <input type="submit" value="Cancel Ticket">
        
    <a href="reservation.jsp">Book Ticket</a>
    </form>
    <br>
</body>
</html>
