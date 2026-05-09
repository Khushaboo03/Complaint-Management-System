package com.project;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;

public class AdminLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        if(req.getParameter("username").equals("admin") &&
           req.getParameter("password").equals("1234")) {

            HttpSession session = req.getSession();
            session.setAttribute("admin", "true");

            res.sendRedirect(req.getContextPath() + "/viewComplaint");
        } else {
            res.getWriter().println("Invalid Login");
        }
    }
}