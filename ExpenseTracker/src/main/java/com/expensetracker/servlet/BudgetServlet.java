package com.expensetracker.servlet;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.expensetracker.util.DBConnection;

public class BudgetServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        int userId = (int) session.getAttribute("userId");

        double amount = Double.parseDouble(request.getParameter("amount"));

        java.time.LocalDate now = java.time.LocalDate.now();
        int month = now.getMonthValue();
        int year = now.getYear();

        try {
            Connection con = DBConnection.getConnection();

            // 🔥 FIRST DELETE OLD
            PreparedStatement delete = con.prepareStatement(
                "DELETE FROM budgets WHERE user_id=? AND month=? AND year=?"
            );
            delete.setInt(1, userId);
            delete.setInt(2, month);
            delete.setInt(3, year);
            delete.executeUpdate();

            // 🔥 THEN INSERT NEW
            PreparedStatement insert = con.prepareStatement(
                "INSERT INTO budgets (user_id, category_id, limit_amount, month, year) VALUES (?,0,?,?,?)"
            );

            insert.setInt(1, userId);
            insert.setDouble(2, amount);
            insert.setInt(3, month);
            insert.setInt(4, year);

            insert.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }

        response.sendRedirect(request.getContextPath() + "/dashboard");
    }
}