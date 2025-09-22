package servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.sql.*;
import dao.DBConnection;

@WebServlet("/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO users(username, password) VALUES(?, ?)"
            );
            ps.setString(1, username);
            ps.setString(2, password);

            int i = ps.executeUpdate();
            if(i > 0){
                response.getWriter().println("Registration successful! <a href='index.jsp'>Login here</a>");
            } else {
                response.getWriter().println("Registration failed! <a href='registration.jsp'>Try again</a>");
            }

        } catch(SQLException e){
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage() + "<br><a href='registration.jsp'>Back</a>");
        }
    }
}
