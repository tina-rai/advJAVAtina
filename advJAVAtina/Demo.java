import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Demo extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        res.setContentType("text/html");
        String user = req.getParameter("name");
        if (user == null) user = "Guest";

        PrintWriter out = res.getWriter();
        out.println("<html><body>");
        out.println("<h1>Hello, " + user + "</h1>");
        out.println("<p>This is running on Tomcat 10 using Jakarta!</p>");
        out.println("</body></html>");
    }
}