package com.expensetracker.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.*;
import javax.servlet.http.*;

import com.expensetracker.util.DBConnection;

public class DeleteTransactionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String idStr = request.getParameter("id");

            if(idStr != null){
                int id = Integer.parseInt(idStr);

                Connection con = DBConnection.getConnection();

                PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM transactions WHERE id=?"
                );
                ps.setInt(1, id);
                ps.executeUpdate();
            }

        } catch(Exception e){
            e.printStackTrace();
        }

        response.sendRedirect(request.getContextPath() + "/dashboard");
    }
}