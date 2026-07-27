<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="MODEL.VienChuc" %>
<%
    // Kiểm tra bảo mật: Nếu chưa đăng nhập thì đá về trang Login
    VienChuc vc = (VienChuc) session.getAttribute("acc");
    if (vc == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản Lý Đánh Giá Viên Chức - Trang Chủ</title>
    <style>
        * { box-sizing: border-box; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; margin: 0; padding: 0; }
        body { background-color: #f4f6f9; color: #333; }

        /* NAVBAR */
        .navbar { background-color: #1a365d; color: white; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .nav-left { display: flex; align-items: center; font-size: 20px; font-weight: 600; letter-spacing: 0.5px;}
        .nav-right { display: flex; align-items: center; gap: 20px; }
        .user-info { text-align: right; line-height: 1.2; }
        .user-info small { font-size: 13px; color: #cbd5e1; }
        .user-info strong { font-size: 16px; }
        .btn-logout { background-color: transparent; color: white; border: 1px solid #cbd5e1; padding: 8px 16px; border-radius: 4px; text-decoration: none; font-size: 14px; transition: all 0.2s; }
        .btn-logout:hover { background-color: #dc2626; border-color: #dc2626; }

        .container { max-width: 1200px; margin: 30px auto; padding: 0 20px; }

        .welcome-banner { background: white; padding: 35px 40px; border-radius: 6px; margin-bottom: 30px; box-shadow: 0 1px 3px rgba(0,0,0,0.1); border-left: 5px solid #2563eb; }
        .welcome-banner h2 { color: #1e3a8a; margin-bottom: 12px; font-size: 22px; }
        .welcome-banner p { color: #475569; font-size: 15px; line-height: 1.6; }

        /* Đã chỉnh lại grid để tự động xuống dòng đẹp mắt khi có 5 thẻ */
        .grid-cards { display: grid; grid-template-columns: repeat(auto-fit, minmax(260px, 1fr)); gap: 25px; }

        .card { background: white; border-radius: 6px; overflow: hidden; text-align: center; padding: 35px 20px; border: 1px solid #e2e8f0; box-shadow: 0 1px 3px rgba(0,0,0,0.05); transition: transform 0.2s, box-shadow 0.2s, border-color 0.2s; position: relative; display: flex; flex-direction: column; justify-content: space-between;}
        .card::before { content: ''; position: absolute; top: 0; left: 0; width: 100%; height: 4px; background-color: #cbd5e1; transition: background-color 0.3s; }
        .card:hover { transform: translateY(-3px); box-shadow: 0 4px 12px rgba(0,0,0,0.08); border-color: #cbd5e1; }
        .card:hover::before { background-color: #2563eb; }

        .card h3 { color: #1e293b; font-size: 17px; margin-bottom: 15px; }
        .card p { color: #64748b; font-size: 14px; line-height: 1.5; margin-bottom: 25px; flex-grow: 1; }

        .btn-action { display: inline-block; background-color: #2563eb; color: white; text-decoration: none; padding: 10px 20px; border-radius: 4px; font-weight: 500; font-size: 14px; transition: background-color 0.2s; }
        .btn-action:hover { background-color: #1d4ed8; }

        /* Đổi màu nút cho thẻ Tổng Hợp để dễ phân biệt */
        .btn-action.btn-special { background-color: #0f172a; }
        .btn-action.btn-special:hover { background-color: #334155; }

        @media (max-width: 992px) { .grid-cards { grid-template-columns: repeat(2, 1fr); } }
        @media (max-width: 600px) { .grid-cards { grid-template-columns: 1fr; } }
    </style>
</head>
<body>

<div class="navbar">
    <div class="nav-left">HỆ THỐNG ĐÁNH GIÁ VIÊN CHỨC</div>
    <div class="nav-right">
        <div class="user-info">
            <small>Xin chào,</small><br>
            <strong><%= vc.getHoten() %></strong>
        </div>
        <a href="LogoutServlet" class="btn-logout">Đăng Xuất</a>
    </div>
</div>

<div class="container">
    <div class="welcome-banner">
        <h2>Bảng Điều Khiển Trung Tâm</h2>
        <p>Hệ thống hỗ trợ quản lý hồ sơ, lập kế hoạch công tác và đánh giá xếp loại viên chức định kỳ. Vui lòng lựa chọn các chức năng nghiệp vụ bên dưới để tiếp tục.</p>
    </div>

    <div class="grid-cards">
        <div class="card">
            <h3>Kế Hoạch Cá Nhân</h3>
            <p>Xem và quản lý bảng kế hoạch khối lượng công việc theo năm học.</p>
            <a href="KeHoachServlet" class="btn-action">Vào Chức Năng</a>
        </div>

        <div class="card">
            <h3>Thực Hiện Của Cá Nhân</h3>
            <p>Cập nhật tiến độ và báo cáo minh chứng kết quả thực hiện công việc.</p>
            <a href="ThucHienServlet" class="btn-action">Vào Chức Năng</a>
        </div>

        <div class="card">
            <h3>Chấm Điểm Cá Nhân</h3>
            <p>Viên chức tự đánh giá và chấm điểm dựa trên kế hoạch đã duyệt.</p>
            <a href="ChamDiemServlet" class="btn-action">Vào Chức Năng</a>
        </div>

        <div class="card">
            <h3>Đánh Giá Viên Chức</h3>
            <p>Hội đồng xem xét, nhận xét và tổng hợp kết quả xếp loại cuối kỳ.</p>
            <a href="DanhGiaServlet" class="btn-action">Vào Chức Năng</a>
        </div>

        <!-- THẺ MỚI THÊM VÀO DÀNH CHO BẢNG TỔNG HỢP -->
        <div class="card" style="border-color: #cbd5e1;">
            <h3>Bảng Tổng Hợp</h3>
            <p>Xem toàn bộ danh sách, điểm số và kết quả xếp loại thi đua của các viên chức trong đơn vị.</p>
            <a href="TongHopServlet" class="btn-action btn-special">Vào Chức Năng</a>
        </div>

        <!-- THẺ THỐNG KÊ (Card thứ 6) -->
        <div class="card" style="border-color: #10b981;">
            <h3>Biểu Đồ Thống Kê</h3>
            <p>Trực quan hóa tỷ lệ phần trăm các mức độ hoàn thành nhiệm vụ của viên chức.</p>
            <a href="ThongKeServlet" class="btn-action" style="background-color: #10b981;">Vào Chức Năng</a>
        </div>
    </div>
</div>

</body>
</html>