<%@ page import="java.util.List" %>
<%@ page import="model.Customer" %>
<%
    List<Customer> list = (List<Customer>) request.getAttribute("listCustomer"); 
%>
<!DOCTYPE html>
<html>
<head>
    <title>Search Customer</title> 
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
    <div class="card shadow-sm">
        <div class="card-body">
            <h4>Search Customer</h4>
            <form class="row g-2" method="get" action="customer">
                <input type="hidden" name="action" value="search">
                <div class="col-md-10">
                    <input type="text" class="form-control" name="name"
                           placeholder="Enter customer name">
                </div>
                <div class="col-md-2 d-grid">
                    <button class="btn btn-primary" type="submit">Search</button>
                </div>
            </form>
        </div>
    </div>

    <% if (list != null && !list.isEmpty()) { %>
    <div class="card shadow-sm mt-4">
        <div class="card-body">
            <table class="table table-hover">
                <thead>
                <tr>
                    <th>Name</th>
                    <th>Phone</th>
                    <th>Address</th>
                    <th></th>
                </tr>
                </thead>
                <tbody>
                <% for (Customer c : list) { %>
                <tr>
                    <td><%= c.getName() %></td>
                    <td><%= c.getPhone() %></td>
                    <td><%= c.getAddress() %></td>
                    <td>
                        <a href="invoice?action=selectInvoicePage&customerId=<%= c.getId() %>"
                           class="btn btn-sm btn-outline-primary">
                            Select invoice
                        </a>
                    </td>
                </tr>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>
    <% } %>
</div>
</body>
</html>
