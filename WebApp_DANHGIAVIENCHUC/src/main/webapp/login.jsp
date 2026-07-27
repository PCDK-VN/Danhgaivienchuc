<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Hệ Thống Đánh Giá Viên Chức - Đăng Nhập</title>
    <style>
        /* Reset cơ bản và set font chữ hiện đại */
        * { box-sizing: border-box; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }

        body {
            margin: 0; padding: 0;
            height: 100vh;
            display: flex; justify-content: center; align-items: center;
            /* Tạo background chuyển màu gradient cực đẹp */
            background: linear-gradient(135deg, #74ebd5 0%, #9face6 100%);
        }

        /* Hiệu ứng thẻ Card nổi bật ở giữa màn hình */
        .login-card {
            background: white;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.2);
            width: 100%; max-width: 420px;
            text-align: center;
        }

        .login-card h2 { margin-top: 0; color: #2c3e50; margin-bottom: 25px; letter-spacing: 1px;}

        .form-group { margin-bottom: 20px; text-align: left; }
        .form-group label { display: block; margin-bottom: 8px; color: #555; font-weight: 600; font-size: 14px;}

        .form-group input {
            width: 100%; padding: 12px 15px;
            border: 1.5px solid #dfe6e9; border-radius: 8px;
            font-size: 15px; transition: all 0.3s;
        }

        /* Hiệu ứng viền sáng lên khi click vào ô nhập liệu */
        .form-group input:focus { border-color: #0984e3; outline: none; box-shadow: 0 0 5px rgba(9, 132, 227, 0.3); }

        .btn-login {
            width: 100%; padding: 14px; margin-top: 10px;
            background-color: #0984e3; color: white;
            border: none; border-radius: 8px;
            font-size: 16px; font-weight: bold; cursor: pointer;
            transition: background-color 0.3s, transform 0.1s;
        }

        .btn-login:hover { background-color: #74b9ff; }
        .btn-login:active { transform: scale(0.98); }

        .error-msg { background-color: #ff7675; color: white; padding: 10px; border-radius: 6px; margin-bottom: 15px; font-size: 14px; }
        .success-msg { background-color: #55efc4; color: #2d3436; padding: 10px; border-radius: 6px; margin-bottom: 15px; font-size: 14px; font-weight: bold;}

        .register-link { margin-top: 25px; font-size: 14px; color: #636e72; }
        .register-link a { color: #0984e3; text-decoration: none; font-weight: bold; transition: color 0.3s;}
        .register-link a:hover { color: #0056b3; text-decoration: underline; }
    </style>
</head>
<body>

<div class="login-card">
    <h2>ĐĂNG NHẬP HỆ THỐNG</h2>

    <%
        String err = (String) request.getAttribute("errorMessage");
        String msg = (String) request.getAttribute("successMessage");
        if (err != null) { %><div class="error-msg"><%= err %></div><% }
    if (msg != null) { %><div class="success-msg"><%= msg %></div><% }
%>

    <form action="LoginServlet" method="POST">
        <div class="form-group">
            <label>Tài khoản</label>
            <input type="text" name="txtUsername" placeholder="Nhập tên đăng nhập..." required autocomplete="off">
        </div>
        <div class="form-group">
            <label>Mật khẩu</label>
            <input type="password" name="txtPassword" placeholder="Nhập mật khẩu..." required>
        </div>
        <button type="submit" class="btn-login">Đăng Nhập</button>
    </form>

    <div class="register-link">
        Chưa có tài khoản viên chức? <a href="dangky.jsp">Đăng ký ngay</a>
    </div>
</div>

</body>
</html>