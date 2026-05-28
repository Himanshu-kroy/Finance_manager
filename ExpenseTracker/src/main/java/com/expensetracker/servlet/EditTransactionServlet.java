package com.expensetracker.servlet;

import java.io.IOException;
import java.sql.*;

import javax.servlet.*;
import javax.servlet.http.*;

import com.expensetracker.util.DBConnection;

public class EditTransactionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM transactions WHERE id=?"
            );
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                request.setAttribute("id", id);
                request.setAttribute("amount", rs.getString("amount"));
                request.setAttribute("type", rs.getString("type"));
                request.setAttribute("category", rs.getString("category"));
                request.setAttribute("note", rs.getString("note"));
                request.setAttribute("date", rs.getString("date"));
            }

        } catch(Exception e){
            e.printStackTrace();
        }

        request.getRequestDispatcher("pages/editTransaction.jsp").forward(request,response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "UPDATE transactions SET amount=?, type=?, category=?, note=?, date=? WHERE id=?"
            );

            ps.setDouble(1, Double.parseDouble(request.getParameter("amount")));
            ps.setString(2, request.getParameter("type"));
            ps.setString(3, request.getParameter("category"));
            ps.setString(4, request.getParameter("note"));
            ps.setString(5, request.getParameter("date"));
            ps.setInt(6, Integer.parseInt(request.getParameter("id")));

            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }

        // 🔥 FIX
        response.sendRedirect(request.getContextPath() + "/dashboard");
    }
}