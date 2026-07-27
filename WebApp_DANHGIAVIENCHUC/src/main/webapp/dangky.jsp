<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="MODEL.TaiKhoanDAO" %>
<%
    // Tự động lấy mã viên chức mới nhất để điền sẵn vào form
    TaiKhoanDAO dao = new TaiKhoanDAO();
    String newMSVC = dao.getMaVienChucMoi();
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đăng Ký Tài Khoản Viên Chức</title>
    <style>
        * { box-sizing: border-box; font-family: 'Segoe UI', Tahoma, sans-serif; }
        body { background-color: #f4f6f9; display: flex; justify-content: center; align-items: center; min-height: 100vh; margin: 0; padding: 20px 0; }
        .register-container { background: #fff; padding: 40px; border-radius: 8px; box-shadow: 0 4px 15px rgba(0,0,0,0.05); width: 100%; max-width: 450px; border-top: 5px solid #2563eb; }
        .header-title { text-align: center; color: #1e3a8a; margin-top: 0; margin-bottom: 25px; text-transform: uppercase; }
        .form-group { margin-bottom: 15px; }
        .form-group label { display: block; margin-bottom: 5px; font-weight: bold; color: #334155; font-size: 14px; }
        .form-group input, .form-group select { width: 100%; padding: 10px; border: 1px solid #cbd5e1; border-radius: 4px; font-size: 14px; }
        .form-group input:focus, .form-group select:focus { border-color: #2563eb; outline: none; }
        .form-group input[readonly] { background-color: #f1f5f9; color: #1e3a8a; font-weight: bold; cursor: not-allowed; }
        .btn-submit { width: 100%; background: #2563eb; color: white; border: none; padding: 12px; border-radius: 4px; font-size: 16px; font-weight: bold; cursor: pointer; transition: 0.2s; margin-top: 10px; }
        .btn-submit:hover { background: #1d4ed8; }
        .error-msg { color: #dc2626; font-size: 13px; text-align: center; margin-bottom: 15px; font-weight: bold; }
        .login-link { text-align: center; margin-top: 20px; font-size: 14px; }
        .login-link a { color: #2563eb; text-decoration: none; font-weight: bold; }
        .login-link a:hover { text-decoration: underline; }
    </style>
</head>
<body>

<div class="register-container">
    <h2 class="header-title">Đăng Ký Tài Khoản</h2>

    <% if (request.getAttribute("error") != null) { %>
    <div class="error-msg">⚠️ <%= request.getAttribute("error") %></div>
    <% } %>

    <form action="DangKyServlet" method="POST">
        <div class="form-group">
            <label>Mã Viên Chức (Tự động sinh):</label>
            <input type="text" name="msvc" value="<%= newMSVC %>" readonly>
        </div>
        <div class="form-group">
            <label>Họ và Tên:</label>
            <input type="text" name="hoten" required placeholder="VD: Nguyễn Văn Anh">
        </div>
        <div class="form-group">
            <label>Tên Đăng Nhập (Tên gọi ngắn):</label>
            <input type="text" name="ten" required placeholder="VD: Anh, Binh, My...">
        </div>
        <div class="form-group">
            <label>Mật Khẩu:</label>
            <input type="password" name="matkhau" required placeholder="Nhập mật khẩu">
        </div>
        <div class="form-group">
            <label>Đơn Vị:</label>
            <select name="msdonvi" required>
                <option value="CN">Khoa Công nghệ thông tin</option>
                <!-- Bạn có thể bổ sung thêm các mã đơn vị khác tùy theo Database -->
            </select>
        </div>
        <div class="form-group">
            <label>Chức Vụ:</label>
            <select name="mschucvu" required>
                <option value="GV">Giảng viên</option>
                <option value="TK">Trưởng khoa</option>
                <!-- Bạn có thể bổ sung thêm các mã chức vụ khác tùy theo Database -->
            </select>
        </div>

        <button type="submit" class="btn-submit">Đăng Ký</button>
    </form>

    <div class="login-link">
        Đã có tài khoản? <a href="login.jsp">Đăng nhập ngay</a>
    </div>
</div>

</body>
</html>