<!-- SelectInvoiceView.jsp -->
<%@ page import="java.util.List" %>
<%@ page import="model.Invoice" %>
<%
    List<Invoice> list = (List<Invoice>) request.getAttribute("listInvoice");
    int customerId = Integer.parseInt(request.getParameter("customerId")); // [M2-18]
%>
<!DOCTYPE html>
<html>
<head>
    <title>Select Invoice</title> 
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
    <h4>Select Unpaid Invoice</h4>
    <table class="table table-hover">
        <thead>
        <tr>
            <th>Invoice ID</th>
            <th>Date</th>
            <th>Status</th>
            <th>Amount</th>
            <th></th>
        </tr>
        </thead>
        <tbody>
        <% for (Invoice inv : list) { %> 
        <tr>
            <td><%= inv.getId() %></td>
            <td><%= inv.getDate() %></td>
            <td><%= inv.getStatus() %></td>
            <td><%= inv.getAmount() %></td>
            <td>
                <a href="invoice?action=detail&invoiceId=<%= inv.getId() %>"
                   class="btn btn-sm btn-outline-primary">
                    View details
                </a>
            </td>
        </tr>
        <% } %>
        </tbody>
    </table>
</div>
</body>
</html>
