package com.expensetracker.servlet;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.expensetracker.util.DBConnection;

public class RegisterServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/pages/register.jsp");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // 🔥 FINAL EMAIL VALIDATION (STRONG)
        String emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        if(email == null || !email.matches(emailRegex)) {
            response.sendRedirect(request.getContextPath() + "/pages/register.jsp?error=invalidEmail");
            return;
        }

        // 🔥 PASSWORD VALIDATION
        if(password == null || password.length() < 6) {
            response.sendRedirect(request.getContextPath() + "/pages/register.jsp?error=weak");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();

            // 🔥 DUPLICATE EMAIL CHECK
            PreparedStatement check = con.prepareStatement(
                "SELECT id FROM users WHERE email=?"
            );
            check.setString(1, email);

            ResultSet rs = check.executeQuery();
            if(rs.next()){
                response.sendRedirect(request.getContextPath() + "/pages/register.jsp?error=exists");
                return;
            }

            // 🔥 INSERT USER
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO users(name,email,password) VALUES(?,?,?)"
            );

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            ps.executeUpdate();

            response.sendRedirect(request.getContextPath() + "/pages/login.jsp?registered=1");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/pages/register.jsp?error=server");
        }
    }
}