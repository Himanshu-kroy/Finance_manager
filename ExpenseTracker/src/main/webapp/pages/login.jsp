<%@ page language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Login</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/auth.css">
</head>

<body>

<div class="glow"></div>

<div class="container">
    <div class="card" id="card">

        <h2>SYSTEM LOGIN</h2>

        <%
        String error = request.getParameter("error");
        if("invalidEmail".equals(error)){
        %>
            <div class="error">Invalid Email Format</div>
        <% } else if("1".equals(error)){ %>
            <div class="error">Invalid Credentials</div>
        <% } %>

        <form action="<%= request.getContextPath() %>/login" method="post">

            <div class="input-group">
                <input type="email" name="email" placeholder="Email" required>
            </div>

            <div class="input-group">
                <input type="password" name="password" placeholder="Password" required>
            </div>

            <button type="submit">ACCESS</button>

        </form>

        <div class="link-row">
            <a href="<%= request.getContextPath() %>/pages/register.jsp" class="link">Register</a>
        </div>

    </div>
</div>

<script src="<%= request.getContextPath() %>/assets/js/auth.js"></script>

</body>
</html>