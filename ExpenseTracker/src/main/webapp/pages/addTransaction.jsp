<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Transaction</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">

</head>
<body>

<div class="sidebar">
    <h2>FinTrack</h2>
    <a href="<%= request.getContextPath() %>/dashboard">Dashboard</a>
</div>

<div class="main">

<h2>Add Transaction</h2>

<form action="<%= request.getContextPath() %>/addTransaction" method="post">

<!-- Amount -->
<input type="number" name="amount" placeholder="Amount" required 
style="padding:8px; margin:5px;"><br><br>

<!-- Type Dropdown -->
<select name="type" 
style="background:#1e293b; color:white; padding:10px; border-radius:5px;">
    <option value="income" style="background:white; color:black;">Income</option>
    <option value="expense" style="background:white; color:black;">Expense</option>
</select>
<br><br>

<!-- Category Dropdown -->
<select name="category" 
style="background:#1e293b; color:white; padding:10px; border-radius:5px;">

<%
List<String> categories = (List<String>) request.getAttribute("categories");

if(categories != null && !categories.isEmpty()){
    for(String c : categories){
%>
    <option style="background:white; color:black;"><%= c %></option>
<%
    }
} else {
%>
    <!-- fallback if categories not loaded -->
    <option style="background:white; color:black;">Salary</option>
    <option style="background:white; color:black;">Business</option>
    <option style="background:white; color:black;">Food</option>
    <option style="background:white; color:black;">Travel</option>
    <option style="background:white; color:black;">Shopping</option>
    <option style="background:white; color:black;">Bills</option>
<%
}
%>

</select>

<br><br>

<!-- Note -->
<input type="text" name="note" placeholder="Note" 
style="padding:8px; margin:5px;"><br><br>

<!-- Date -->
<input type="date" name="date" required 
style="padding:8px; margin:5px;"><br><br>

<!-- Button -->
<button type="submit" 
style="padding:10px 20px; background:#3b82f6; color:white; border:none; border-radius:5px;">
    Add Transaction
</button>

</form>

<br>

<a href="<%= request.getContextPath() %>/dashboard">Back</a>

</div>

</body>
</html>