package in.sp.controller;

import java.io.IOException;
import java.io.PrintWriter;
import in.sp.service.loginservice;
import in.sp.beans.User;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/loginform")
public class logincontroller extends HttpServlet 
{
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String myemail = req.getParameter("email1");
        String mypass = req.getParameter("pass1");

        loginservice logserv = new loginservice();
        User us = logserv.loginservices(myemail, mypass);

        if (us != null) {
            HttpSession session = req.getSession();
            session.setAttribute("session_user", us);
            RequestDispatcher rd = req.getRequestDispatcher("/profile.jsp");
            rd.forward(req, resp);
        } else {
            out.println("<h3 style='color:red'>Email or password didn't match</h3>");
            RequestDispatcher rd = req.getRequestDispatcher("/login.html");
            rd.include(req, resp);
        }
    }
}
