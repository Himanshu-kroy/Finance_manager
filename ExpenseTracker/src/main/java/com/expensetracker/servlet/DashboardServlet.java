package com.expensetracker.servlet;

import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.expensetracker.util.DBConnection;

public class DashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        int userId = (int) session.getAttribute("userId");

        String typeFilter = request.getParameter("type");
        String fromDate = request.getParameter("from");
        String toDate = request.getParameter("to");

        double income = 0;
        double expense = 0;
        double budget = 0;

        List<Map<String,String>> list = new ArrayList<>();

        double[] monthlyIncome = new double[12];
        double[] monthlyExpense = new double[12];

        try {
            Connection con = DBConnection.getConnection();

            // 🔥 BASE QUERY
            String query = "SELECT * FROM transactions WHERE user_id=?";
            
            if(typeFilter != null && !typeFilter.isEmpty()){
                query += " AND type=?";
            }
            if(fromDate != null && !fromDate.isEmpty()){
                query += " AND date >= ?";
            }
            if(toDate != null && !toDate.isEmpty()){
                query += " AND date <= ?";
            }

            PreparedStatement ps = con.prepareStatement(query);

            int index = 1;
            ps.setInt(index++, userId);

            if(typeFilter != null && !typeFilter.isEmpty()){
                ps.setString(index++, typeFilter);
            }
            if(fromDate != null && !fromDate.isEmpty()){
                ps.setString(index++, fromDate);
            }
            if(toDate != null && !toDate.isEmpty()){
                ps.setString(index++, toDate);
            }

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                int id = rs.getInt("id");
                double amt = rs.getDouble("amount");
                String type = rs.getString("type");

                java.sql.Date date = rs.getDate("date");

                if(date != null){
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(date);
                    int month = cal.get(Calendar.MONTH);

                    if(type.equals("income")) {
                        income += amt;
                        monthlyIncome[month] += amt;
                    } else {
                        expense += amt;
                        monthlyExpense[month] += amt;
                    }
                }

                Map<String,String> row = new HashMap<>();
                row.put("id", String.valueOf(id));
                row.put("amount", rs.getString("amount"));
                row.put("type", type);
                row.put("category", rs.getString("category"));
                row.put("note", rs.getString("note"));
                row.put("date", rs.getString("date"));

                list.add(row);
            }

            // Budget fetch
            java.time.LocalDate now = java.time.LocalDate.now();

            PreparedStatement bps = con.prepareStatement(
                "SELECT limit_amount FROM budgets WHERE user_id=? AND month=? AND year=?"
            );
            bps.setInt(1, userId);
            bps.setInt(2, now.getMonthValue());
            bps.setInt(3, now.getYear());

            ResultSet brs = bps.executeQuery();
            if(brs.next()){
                budget = brs.getDouble("limit_amount");
            }

        } catch(Exception e){
            e.printStackTrace();
        }

        request.setAttribute("income", income);
        request.setAttribute("expense", expense);
        request.setAttribute("balance", income - expense);
        request.setAttribute("transactions", list);

        request.setAttribute("monthlyIncome", monthlyIncome);
        request.setAttribute("monthlyExpense", monthlyExpense);
        request.setAttribute("budget", budget);

        request.getRequestDispatcher("pages/dashboard.jsp").forward(request,response);
    }
}