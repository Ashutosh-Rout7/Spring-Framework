/*package in.sp.avoidjsp;

import java.io.IOException;
import java.io.PrintWriter;
import in.sp.beans.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/pro")
public class profileservlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        User us = (User) request.getSession().getAttribute("session_user");

        if (us == null) {
            response.sendRedirect("login.html");
            return;
        }

        out.println("<html><body style='background-color: lime;'>");
        out.println("<h3>WELCOME : " + us.getName() + "</h3>");
        out.println("<h3>EMAIL : " + us.getEmail() + "</h3>");
        out.println("<h3>CITY : " + us.getCity() + "</h3>");
        out.println("<a href='logout'>LOGOUT</a>");
        out.println("</body></html>");
    }
}
*/