package com.expensetracker.servlet;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.expensetracker.util.DBConnection;

public class LoginServlet extends HttpServlet {

    // 🔥 HANDLE DIRECT ACCESS (/login)
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
    }

    // 🔥 HANDLE LOGIN
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // 🔥 SAME STRONG EMAIL VALIDATION
        String emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        if(email == null || !email.matches(emailRegex)) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp?error=invalidEmail");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT id FROM users WHERE email=? AND password=?"
            );

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                // 🔥 RESET SESSION (IMPORTANT)
                HttpSession oldSession = request.getSession(false);
                if (oldSession != null) {
                    oldSession.invalidate();
                }

                HttpSession session = request.getSession(true);
                session.setAttribute("userId", rs.getInt("id"));

                response.sendRedirect(request.getContextPath() + "/dashboard");

            } else {
                response.sendRedirect(request.getContextPath() + "/pages/login.jsp?error=1");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp?error=server");
        }
    }
}