package Lab15_Servlet_DB;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet; // Added for easy mapping

@WebServlet("/showStudents") // This maps the URL so you don't strictly need web.xml
public class DBServlet extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        PrintWriter out = res.getWriter();
        res.setContentType("text/html");
        try {
            // Load the driver explicitly
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // UPDATE: Change "YOUR_PASSWORD_HERE" to the password you use for MySQL
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/test", "root", "admin123");
            
            Statement s = c.createStatement();
            ResultSet rs = s.executeQuery("select * from student");

            out.println("<html><body><h2>Student List:</h2>");
            while(rs.next()){
                out.println(rs.getInt(1) + " - " + rs.getString(2) + "<br>");
            }
            out.println("</body></html>");
            
            c.close(); // Good practice to close connections
        } catch(Exception e) { 
            out.println("Error: " + e.getMessage());
            e.printStackTrace(out); // This helps you see the full error in the browser
        }
    }
}
