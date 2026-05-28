<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/auth.css">
</head>

<body>

<div class="container">
    <div class="card">

        <h2>Create Account</h2>

        <%
        String error = request.getParameter("error");

        if("invalidEmail".equals(error)){
        %>
            <div class="error">Invalid Email Format</div>
        <% } else if("exists".equals(error)){ %>
            <div class="error">Email already registered</div>
        <% } else if("weak".equals(error)){ %>
            <div class="error">Password must be at least 6 characters</div>
        <% } %>

        <form action="<%= request.getContextPath() %>/register" method="post">

            <div class="input-group">
                <input type="text" name="name" placeholder="Full Name" required>
            </div>

            <div class="input-group">
                <input type="email" name="email" placeholder="Email" required>
            </div>

            <div class="input-group">
                <input type="password" name="password" placeholder="Password" required>
            </div>

            <button type="submit">Register</button>

        </form>

        <div class="link-row">
            <a href="<%= request.getContextPath() %>/pages/login.jsp" class="link">Back to Login</a>
        </div>

    </div>
</div>

</body>
</html>