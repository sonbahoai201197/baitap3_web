<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Trang Chủ</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            text-align: center;
            margin-top: 100px;
            background: linear-gradient(to right, #83a4d4, #b6fbff);
        }
        h1 {
            color: #2c3e50;
        }
        a.button {
            display: inline-block;
            padding: 12px 24px;
            margin-top: 20px;
            background-color: #3498db;
            color: white;
            text-decoration: none;
            border-radius: 8px;
            font-weight: bold;
        }
        a.button:hover {
            background-color: #2980b9;
        }
    </style>
</head>
<body>
    <h1>✨ Chào mừng đến với Bình Nguyên Vô Tận ✨</h1>
    <p>Bấm vào nút bên dưới để đăng nhập</p>
    <a href="${pageContext.request.contextPath}/login" class="button">Đăng nhập</a>
</body>
</html>