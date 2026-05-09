package com.project;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;

public class UserLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String username = req.getParameter("username");

        HttpSession session = req.getSession();
        session.setAttribute("user", username);

        // ✅ CORRECT REDIRECT
        res.sendRedirect(req.getContextPath() + "/registerPage");
    }
}