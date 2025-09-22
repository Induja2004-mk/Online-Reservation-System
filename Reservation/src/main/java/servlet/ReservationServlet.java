package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;

import dao.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ReservationServlet")
public class ReservationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user_id") == null) {
            out.println("<h3>Please login first.</h3><a href='index.jsp'>Login</a>");
            return;
        }
        int user_id = (Integer) session.getAttribute("user_id");

        String train_number = request.getParameter("train_number");
        String train_name = request.getParameter("train_name");
        String class_type = request.getParameter("class_type");
        String journey_date = request.getParameter("journey_date");
        String from_place = request.getParameter("from_place");
        String to_place = request.getParameter("to_place");
        String pnr_number = "PNR" + user_id + train_number + System.currentTimeMillis();

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO reservations(user_id, train_number, train_name, class_type, journey_date, from_place, to_place, pnr_number) VALUES(?,?,?,?,?,?,?,?)"
            );
            ps.setInt(1, user_id);
            ps.setString(2, train_number);
            ps.setString(3, train_name);
            ps.setString(4, class_type);
            ps.setDate(5, Date.valueOf(journey_date));
            ps.setString(6, from_place);
            ps.setString(7, to_place);
            ps.setString(8, pnr_number);
            ps.executeUpdate();

            out.println("<h3>Ticket booked successfully! PNR: " + pnr_number + "</h3>");
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
