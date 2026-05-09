package com.project;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class ViewComplaintServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // Session Check
        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("admin") == null) {
            res.sendRedirect(req.getContextPath() + "/adminLogin.html");
            return;
        }

        // Logout Check
        String action = req.getParameter("action");

        if (action != null && action.equals("logout")) {

            session.invalidate();

            res.sendRedirect(req.getContextPath() + "/index.html");
            return;
        }

        res.setContentType("text/html");

        PrintWriter out = res.getWriter();

        out.println("<html>");
        out.println("<head>");

        out.println("<title>Admin Dashboard</title>");

        // CSS File
        out.println("<link rel='stylesheet' href='css/style.css'>");

        // Extra Styling
        out.println("<style>");

        out.println(".table-container { width:90%; margin:auto; }");

        out.println("table {");
        out.println("width:100%;");
        out.println("border-collapse:collapse;");
        out.println("margin-top:20px;");
        out.println("}");

        out.println("th {");
        out.println("background:#667eea;");
        out.println("color:white;");
        out.println("padding:12px;");
        out.println("}");

        out.println("td {");
        out.println("padding:10px;");
        out.println("border-bottom:1px solid #ddd;");
        out.println("text-align:center;");
        out.println("}");

        out.println("tr:nth-child(even){");
        out.println("background:#f2f2f2;");
        out.println("}");

        out.println("tr:hover{");
        out.println("background:#dfe6ff;");
        out.println("}");

        out.println(".top {");
        out.println("display:flex;");
        out.println("justify-content:space-between;");
        out.println("align-items:center;");
        out.println("margin-bottom:20px;");
        out.println("}");

        out.println(".logout {");
        out.println("background:#ff5e5e;");
        out.println("padding:8px 12px;");
        out.println("color:white;");
        out.println("border-radius:6px;");
        out.println("text-decoration:none;");
        out.println("}");

        out.println(".logout:hover {");
        out.println("background:#e63939;");
        out.println("}");

        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<div class='container table-container'>");

        // Top Header
        out.println("<div class='top'>");

        out.println("<h2>Admin Dashboard</h2>");

        // Logout Button
        out.println("<a href='viewComplaint?action=logout' class='logout'>Logout</a>");

        out.println("</div>");

        // Table
        out.println("<table>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Name</th>");
        out.println("<th>Complaint</th>");
        out.println("</tr>");

        Connection con = null;
        Statement st = null;
        ResultSet rs = null;

        try {

            // Database Connection
            con = DBConnection.getConnection();

            st = con.createStatement();

            rs = st.executeQuery("SELECT * FROM complaints");

            while (rs.next()) {

                out.println("<tr>");

                out.println("<td>" + rs.getInt("id") + "</td>");

                out.println("<td>" + rs.getString("name") + "</td>");

                out.println("<td>" + rs.getString("issue") + "</td>");

                out.println("</tr>");
            }

        } catch (Exception e) {

            out.println("<tr>");
            out.println("<td colspan='3'>Error : " + e.getMessage() + "</td>");
            out.println("</tr>");

            e.printStackTrace();

        } finally {

            try {
                if (rs != null)
                    rs.close();
            } catch (Exception e) {
            }

            try {
                if (st != null)
                    st.close();
            } catch (Exception e) {
            }

            try {
                if (con != null)
                    con.close();
            } catch (Exception e) {
            }
        }

        out.println("</table>");

        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}