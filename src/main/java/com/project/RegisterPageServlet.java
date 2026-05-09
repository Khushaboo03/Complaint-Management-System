package com.project;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;

public class RegisterPageServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if(session == null || session.getAttribute("user") == null){
            res.sendRedirect(req.getContextPath() + "/userLogin.html");
            return;
        }

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<html><head>");
        out.println("<title>Register Complaint</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");

        out.println("<style>");
        out.println(".top { display:flex; justify-content:space-between; }");
        out.println(".logout { background:#ff5e5e; color:white;  height:20px; padding:8px 12px; border-radius:6px; text-decoration:none; }");
        out.println("</style>");

        out.println("</head><body>");

        out.println("<div class='container'>");

        out.println("<div class='top'>");
        out.println("<h2>Register Complaint</h2>");
        out.println("<a href='" + req.getContextPath() + "/index.html' class='logout'>Logout</a>");
        out.println("</div>");

        out.println("<form action='" + req.getContextPath() + "/addComplaint' method='post'>");
        out.println("<input type='text' name='name' placeholder='Your Name' required>");
        out.println("<textarea name='issue' placeholder='Enter issue here...' required></textarea>");
        out.println("<button type='submit'>Submit</button>");
        out.println("</form>");

        out.println("</div></body></html>");
    }
}