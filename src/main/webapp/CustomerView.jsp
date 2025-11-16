<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Customer Home</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<nav class="navbar navbar-dark bg-dark">
    <div class="container-fluid">
        <span class="navbar-brand">Garage Management</span>
    </div>
</nav>

<div class="container py-4">
    <div class="card shadow-sm">
        <div class="card-body">
            <h3 class="card-title">Welcome, Customer</h3>
            <!-- [M1-1] Customer chọn chức năng -->
            <a href="SearchView.jsp" class="btn btn-primary mt-3">
                Search Service / Part
            </a> <!-- [M1-2] chuyển sang SearchView.jsp -->
        </div>
    </div>
</div>
</body>
</html>
