<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Garage Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(135deg, #191919, #2b2b2b);
            color: #eee;
            font-family: 'Segoe UI', sans-serif;
        }
        .container-center {
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            flex-direction: column;
        }
        .btn-login {
            background: #ff9900;
            color: white;
            padding: 12px 24px;
            font-size: 18px;
            border-radius: 8px;
            font-weight: bold;
            transition: 0.3s;
        }
        .btn-login:hover {
            background: #cc7a00;
        }
        h1 {
            font-size: 48px;
            font-weight: bold;
            margin-bottom: 20px;
        }
        p {
            font-size: 20px;
            opacity: 0.8;
        }
    </style>
</head>

<body>
<div class="container-center text-center">
    <h1>🚗 Garage Management System</h1>
    <p>Quản lý sửa chữa – dịch vụ – thanh toán – kho phụ tùng</p>

    <a href="LoginView.jsp" class="btn btn-login mt-4">Đăng nhập</a>
</div>
</body>
</html>
