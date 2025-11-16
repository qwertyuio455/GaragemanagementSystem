<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.ServicePart" %>
<%
    ServicePart sp = (ServicePart) request.getAttribute("servicePart"); // [M1-25]
%>
<!DOCTYPE html>
<html>
<head>
    <title>Service / Part Detail</title> 
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
    <div class="card shadow-sm">
        <div class="card-body">
            <h4><%= sp.getName() %></h4>
            <p>Type: <%= sp.getType() %></p>
            <p>Price: <%= sp.getUnitPrice() %></p>
            <p>Description: <%= sp.getDes() %></p>
            <a href="SearchView.jsp" class="btn btn-secondary">Back</a>
        </div>
    </div>
</div>
</body>
</html>
