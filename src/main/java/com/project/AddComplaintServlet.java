package com.project;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class AddComplaintServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String issue = req.getParameter("issue");

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO complaints(name, issue) VALUES(?, ?)"
            );

            ps.setString(1, name);
            ps.setString(2, issue);

            ps.executeUpdate();

            PrintWriter out = res.getWriter();

            out.println("<html><head>");
            out.println("<link rel='stylesheet' href='css/style.css'>");
            out.println("</head><body>");

            out.println("<div class='container'>");
            out.println("<h2>Complaint Submitted Successfully ✅</h2>");
            out.println("<a href='registerPage' class='btn'>Add Another Complaint</a>");
            out.println("<br><br>");
            out.println("<a href='index.html' class='btn'>Home</a>");
            out.println("</div>");

            out.println("</body></html>");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}