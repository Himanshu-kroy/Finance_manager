<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashboard</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">
<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>

</head>

<body>

<!-- SIDEBAR -->
<div class="sidebar">
    <h2>FinTrack</h2>
    <a href="#">Dashboard</a>
    <a href="<%= request.getContextPath() %>/categories">Add Transaction</a>
    <a href="<%= request.getContextPath() %>/logout">Logout</a>
</div>

<!-- MAIN -->
<div class="main">

<!-- HEADER -->
<div class="navbar">
    <div>
        <h2 style="margin:0;">Dashboard</h2>
        <p style="margin:5px 0;color:#aaa;">Track your financial activity</p>
    </div>
    <div style="color:#aaa;">Welcome</div>
</div>

<!-- CARDS -->
<div class="cards">

    <div class="card">
        <h4>Income</h4>
        <p class="income">&#8377; <%= request.getAttribute("income") %></p>
    </div>

    <div class="card">
        <h4>Expense</h4>
        <p class="expense">&#8377; <%= request.getAttribute("expense") %></p>
    </div>

    <div class="card">
        <h4>Balance</h4>
        <p>&#8377; <%= request.getAttribute("balance") %></p>
    </div>

</div>

<!-- ✅ FIXED BUDGET SECTION -->
<div style="margin-top:40px;">

<h3>Monthly Budget</h3>

<div style="
    padding:25px;
    border-radius:20px;
    background: rgba(255,255,255,0.04);
    backdrop-filter: blur(20px);
    max-width:600px;
">

<form action="<%= request.getContextPath() %>/setBudget" method="post">

<input type="number" name="amount" placeholder="Set Monthly Budget" required>
<br><br>
<button type="submit">Set Budget</button>

</form>

<br>

<%
double budget = (double) request.getAttribute("budget");
double expense = (double) request.getAttribute("expense");

double percent = 0;
if(budget > 0){
    percent = (expense / budget) * 100;
    if(percent > 100) percent = 100;
}
%>

<div style="background: rgba(255,255,255,0.1); height:12px; border-radius:10px; overflow:hidden;">
    <div style="
        width:<%= percent %>%;
        height:12px;
        background:<%= percent > 80 ? "#ef4444" : "#22c55e" %>;
        transition:0.5s;
    "></div>
</div>

<br>

<p>Spent: ₹ <%= expense %> / ₹ <%= budget %></p>
<p>Usage: <%= String.format("%.1f", percent) %>%</p>

<% if(percent >= 100){ %>
<p style="color:#ef4444;">⚠ Budget exceeded</p>
<% } %>

</div>

</div>

<!-- CHART -->
<div style="margin-top:40px;">
    <h3>Analytics</h3>

    <div style="
        padding:20px;
        border-radius:15px;
        background: rgba(255,255,255,0.05);
        backdrop-filter: blur(15px);
    ">
        <canvas id="financeChart"></canvas>
    </div>
</div>
<!-- FILTER BAR -->
<div class="filter-box">

<form method="get" action="<%= request.getContextPath() %>/dashboard" class="filter-form">

<select name="type">
    <option value="">All</option>
    <option value="income">Income</option>
    <option value="expense">Expense</option>
</select>

<input type="date" name="from">
<input type="date" name="to">

<button type="submit">Apply Filter</button>

</form>

</div>

<!-- TRANSACTIONS -->
<div style="margin-top:40px;">

    <div style="display:flex; justify-content:space-between; align-items:center;">
        <h3 style="margin:0;">Transactions</h3>
        <span style="color:#888;">Recent Activity</span>
    </div>

    <div style="
        margin-top:20px;
        padding:20px;
        border-radius:15px;
        background: rgba(255,255,255,0.04);
        backdrop-filter: blur(15px);
    ">

        <table>

            <tr>
                <th>Amount</th>
                <th>Type</th>
                <th>Category</th>
                <th>Note</th>
                <th>Date</th>
                <th>Action</th>
            </tr>

            <%
            List<Map<String,String>> list = (List<Map<String,String>>)request.getAttribute("transactions");
            for(Map<String,String> r:list){
            %>

            <tr>
                <td>&#8377; <%=r.get("amount")%></td>
                <td class="<%=r.get("type")%>"><%=r.get("type")%></td>
                <td><%=r.get("category")%></td>
                <td><%=r.get("note")%></td>
                <td><%=r.get("date")%></td>

                <td>
                    <a href="<%= request.getContextPath() %>/editTransaction?id=<%=r.get("id")%>">Edit</a>
                    |
                    <a href="<%= request.getContextPath() %>/deleteTransaction?id=<%=r.get("id")%>"
                       onclick="return confirm('Delete this transaction?')">Delete</a>
                </td>
            </tr>

            <% } %>

        </table>

    </div>

</div>

</div>

<!-- CHART SCRIPT -->
<script>
const incomeData = [
<%
double[] inc = (double[])request.getAttribute("monthlyIncome");
for(int i=0;i<12;i++){
    out.print(inc[i]);
    if(i<11) out.print(",");
}
%>
];

const expenseData = [
<%
double[] exp = (double[])request.getAttribute("monthlyExpense");
for(int i=0;i<12;i++){
    out.print(exp[i]);
    if(i<11) out.print(",");
}
%>
];

new Chart(document.getElementById('financeChart'), {
    type: 'bar',
    data: {
        labels: ['Jan','Feb','Mar','Apr','May','Jun','Jul','Aug','Sep','Oct','Nov','Dec'],
        datasets: [
            {
                label: 'Income',
                data: incomeData,
                backgroundColor: 'rgba(255,255,255,0.7)'
            },
            {
                label: 'Expense',
                data: expenseData,
                backgroundColor: 'rgba(150,150,150,0.7)'
            }
        ]
    },
    options: {
        plugins: {
            legend: {
                labels: { color: 'white' }
            }
        },
        scales: {
            x: { ticks: { color: 'white' } },
            y: { ticks: { color: 'white' } }
        }
    }
});
</script>

</body>
</html>