<%@ page import="java.util.List" %>
<%@ page import="model.ServicePart" %>
<%
    List<ServicePart> list = (List<ServicePart>) request.getAttribute("listServicePart"); // [M2-45][M2-46]
    String message = (String) request.getAttribute("message");
    int invoiceId = Integer.parseInt(request.getParameter("invoiceId")); // [M2-39]
%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Service / Part</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
    <h4>Add Service / Part to Invoice #<%= invoiceId %></h4>
    <p class="text-danger"><%= message != null ? message : "" %></p>

    <form class="row g-2" method="get" action="servicePart">
        <input type="hidden" name="action" value="search">
        <input type="hidden" name="from" value="addToInvoice">
        <input type="hidden" name="invoiceId" value="<%= invoiceId %>">
        <div class="col-md-9">
            <input type="text" name="keyword" class="form-control" placeholder="Keyword">
        </div>
        <div class="col-md-3 d-grid">
            <button class="btn btn-primary" type="submit">Search</button>
        </div>
    </form>

    <% if (list != null && !list.isEmpty()) { %>
    <table class="table table-hover mt-4">
        <thead>
        <tr>
            <th>Name</th>
            <th>Type</th>
            <th>Price</th>
            <th>Quantity</th>
            <th></th>
        </tr>
        </thead>
        <tbody>
        <% for (ServicePart sp : list) { %>
        <tr>
            <td><%= sp.getName() %></td>
            <td><%= sp.getType() %></td>
            <td><%= sp.getUnitPrice() %></td>
            <td>
                <form class="d-flex" method="post" action="invoiceLine">
                    <input type="hidden" name="invoiceId" value="<%= invoiceId %>">
                    <input type="hidden" name="servicePartId" value="<%= sp.getId() %>">
                    <input type="number" name="quantity" class="form-control form-control-sm me-2" value="1" min="1">
                    <button class="btn btn-sm btn-success" type="submit">Add</button>
                </form>
            </td>
        </tr>
        <% } %>
        </tbody>
    </table>
    <% } %>
</div>
</body>
</html>
