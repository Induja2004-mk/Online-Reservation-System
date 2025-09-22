<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    // Use the implicit session object in JSP
    if (session == null || session.getAttribute("user_id") == null) {
        response.sendRedirect("index.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Book Ticket - Reservation System</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
    <h2>Book Ticket</h2>
    <form action="ReservationServlet" method="post" class="book">
        <label>Train Number:</label>
        <input type="text" name="train_number" required><br><br>
        <label>Train Name:</label>
        <input type="text" name="train_name" required><br><br>
        <label>Class Type:</label>
        <input type="text" name="class_type" required><br><br>
        <label>Journey Date:</label>
        <input type="date" name="journey_date" required><br><br>
        <label>From:</label>
        <input type="text" name="from_place" required><br><br>
        <label>To:</label>
        <input type="text" name="to_place" required><br><br>
        <input type="submit" value="Book Ticket">
        
    <a href="cancellation.jsp">Cancel Ticket</a>
    </form>
    
</body>
</html>
