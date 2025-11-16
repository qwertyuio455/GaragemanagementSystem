<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.ServicePart" %>
<%
    List<ServicePart> list = (List<ServicePart>) request.getAttribute("listServicePart");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Search Service/Part</title> <!-- [M1-3] -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
    <div class="card shadow-sm">
        <div class="card-body">
            <h4 class="card-title mb-3">Search Service / Part</h4>
            <!-- [M1-4] nhập keyword & click Search -->
            <!-- [M1-5] form gửi request tới ServicePartController -->
            <form class="row g-2" method="get" action="servicePart">
                <input type="hidden" name="action" value="search">
                <div class="col-md-10">
                    <input type="text" class="form-control" name="keyword"
                           placeholder="Enter keyword..."
                           value="<%= request.getParameter("keyword") != null ? request.getParameter("keyword") : "" %>">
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
            <!-- [M1-14] hiển thị list services/parts -->
            <table class="table table-hover">
                <thead>
                <tr>
                    <th>#</th>
                    <th>Name</th>
                    <th>Type</th>
                    <th>Price</th>
                    <th></th>
                </tr>
                </thead>
                <tbody>
                <%
                    int idx = 1;
                    for (ServicePart sp : list) {
                %>
                <tr>
                    <td><%= idx++ %></td>
                    <td><%= sp.getName() %></td>
                    <td><%= sp.getType() %></td>
                    <td><%= sp.getUnitPrice() %></td>
                    <td>
                        <!-- [M1-15] customer chọn một service/part -->
                        <!-- [M1-16] gửi request tới ServicePartController để load DetailView.jsp -->
                        <a href="servicePart?action=detail&id=<%= sp.getId() %>"
                           class="btn btn-sm btn-outline-primary">
                            View details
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
