package com.expensetracker.filter;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class AuthFilter implements Filter {

    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        String uri = request.getRequestURI();
        String context = request.getContextPath();

        HttpSession session = request.getSession(false);
        boolean loggedIn = (session != null && session.getAttribute("userId") != null);

        // 🔥 PUBLIC PATHS (VERY IMPORTANT)
        boolean isPublic =
                uri.endsWith("login.jsp") ||
                uri.contains("/login") ||
                uri.contains("/register") ||
                uri.contains("/assets") ||
                uri.contains("/css") ||
                uri.contains("/js");

        // 🔥 MAIN LOGIC
        if (loggedIn) {
            chain.doFilter(req, res);
        } else if (isPublic) {
            chain.doFilter(req, res);
        } else {
            response.sendRedirect(context + "/pages/login.jsp");
        }
    }
}