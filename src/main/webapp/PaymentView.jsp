<%
    String invoiceId = request.getParameter("invoiceId"); 
    String amount = request.getParameter("amount");
    String message = (String) request.getAttribute("message");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Payment</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
    <h4>Payment for Invoice #<%= invoiceId %></h4>
    <p>Total amount: <strong><%= amount %></strong></p> <!-- [M2-59] -->
    <p class="text-success"><%= message != null ? message : "" %></p>
    <!-- [M2-60][M2-61] -->
    <form method="post" action="payment">
        <input type="hidden" name="invoiceId" value="<%= invoiceId %>">
        <input type="hidden" name="amount" value="<%= amount %>">
        <div class="mb-3">
            <label class="form-label">Payment method</label>
            <select name="method" class="form-select">
                <option value="CASH">Cash</option>
                <option value="CARD">Card</option>
            </select>
        </div>
        <button class="btn btn-success" type="submit">Confirm</button> <!-- [M2-61][M2-62] -->
    </form>

    <form class="mt-3" method="get" action="printInvoice">
        <input type="hidden" name="invoiceId" value="<%= invoiceId %>">
        <button class="btn btn-outline-secondary">Print invoice</button> <!-- [M2-70][M2-71] -->
    </form>
</div>
</body>
</html>
