<%@ page import="model.Invoice" %>
<%
    Invoice invoice = (Invoice) request.getAttribute("invoice"); // [M2-33][M2-34]
%>
<!DOCTYPE html>
<html>
<head>
    <title>Invoice Details</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
    <h4>Invoice #<%= invoice.getId() %></h4>

    <a href="AddServicePartView.jsp?invoiceId=<%= invoice.getId() %>"
       class="btn btn-outline-secondary mt-3">
        Add service / part
    </a>

    <form class="mt-3" method="get" action="PaymentView.jsp">
        <input type="hidden" name="invoiceId" value="<%= invoice.getId() %>">
        <input type="hidden" name="amount" value="<%= invoice.getAmount() %>">
        <button class="btn btn-success">Pay</button> <!-- [M2-56] -->
    </form>
</div>
</body>
</html>
