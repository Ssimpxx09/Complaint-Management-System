import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AddComplaintServlet")
public class AddComplaintServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException{
	
        String category = request.getParameter("category");
        String description = request.getParameter("description");
    try {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                   "INSERT INTO complaints (category, description) VALUES (?, ?)"
                );

        ps.setString(1, category);
        ps.setString(2, description);
        ps.executeUpdate();
        response.getWriter().println("Complaint Added ✅");
        }
    catch(Exception e) {
        e.printStackTrace();
        }
    }
}