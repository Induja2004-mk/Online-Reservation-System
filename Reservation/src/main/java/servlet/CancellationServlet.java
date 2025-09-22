package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import dao.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CancellationServlet")
public class CancellationServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pnr_number = request.getParameter("pnr_number");
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM reservations WHERE pnr_number=?"
            );
            ps.setString(1, pnr_number);
            int rows = ps.executeUpdate();

            if (rows > 0) response.getWriter().println("Ticket cancelled successfully!");
            else response.getWriter().println("PNR not found!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
