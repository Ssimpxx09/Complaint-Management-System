import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/complaint_db", "root", "root123");

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM complaints WHERE id=?");

            ps.setInt(1, id);
            ps.executeUpdate();

            // redirect back to view page
            response.sendRedirect("viewComplaints.jsp");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}