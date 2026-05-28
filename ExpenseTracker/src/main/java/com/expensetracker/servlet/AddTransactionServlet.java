package com.expensetracker.servlet;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.expensetracker.util.DBConnection;

public class AddTransactionServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            HttpSession session = request.getSession();
            int userId = (int) session.getAttribute("userId");

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO transactions(user_id,amount,type,category,note,date) VALUES(?,?,?,?,?,?)"
            );

            ps.setInt(1, userId);
            ps.setDouble(2, Double.parseDouble(request.getParameter("amount")));
            ps.setString(3, request.getParameter("type"));
            ps.setString(4, request.getParameter("category"));
            ps.setString(5, request.getParameter("note"));
            ps.setString(6, request.getParameter("date"));

            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }

        response.sendRedirect("dashboard");
    }
}