package com.expensetracker.servlet;

import java.io.IOException;
import java.sql.*;
import java.util.*;

import javax.servlet.*;
import javax.servlet.http.*;

import com.expensetracker.util.DBConnection;

public class CategoryServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<String> categories = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT name FROM categories"
            );

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                categories.add(rs.getString("name"));
            }

        } catch(Exception e){
            e.printStackTrace();
        }

        request.setAttribute("categories", categories);

        request.getRequestDispatcher("pages/addTransaction.jsp").forward(request, response);
    }
}