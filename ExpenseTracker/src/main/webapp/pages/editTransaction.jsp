<%@ page contentType="text/html; charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Transaction</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">

</head>

<body>

<div class="sidebar">
    <h2>FinTrack</h2>
    <a href="<%= request.getContextPath() %>/dashboard">Dashboard</a>
    <a href="<%= request.getContextPath() %>/categories">Add Transaction</a>
    <a href="<%= request.getContextPath() %>/logout">Logout</a>
</div>

<div class="main">

    <div class="navbar">
        <h2>Edit Transaction</h2>
        <span>Modify your entry</span>
    </div>

    <div class="form-card">

        <form action="<%= request.getContextPath() %>/editTransaction" method="post">

            <input type="hidden" name="id" value="<%= request.getAttribute("id") %>">

            <div class="form-grid">

                <div>
                    <label>Amount</label>
                    <input type="number" name="amount"
                           value="<%= request.getAttribute("amount") %>" required>
                </div>

                <div>
                    <label>Type</label>
                    <select name="type">
                        <option value="income">Income</option>
                        <option value="expense">Expense</option>
                    </select>
                </div>

                <div>
                    <label>Category</label>
                    <input type="text" name="category"
                           value="<%= request.getAttribute("category") %>">
                </div>

                <div>
                    <label>Date</label>
                    <input type="date" name="date"
                           value="<%= request.getAttribute("date") %>" required>
                </div>

                <div class="full-width">
                    <label>Note</label>
                    <input type="text" name="note"
                           value="<%= request.getAttribute("note") %>">
                </div>

                <div class="full-width">
                    <button type="submit">Update Transaction</button>
                </div>

            </div>

        </form>

    </div>

</div>

</body>
</html>