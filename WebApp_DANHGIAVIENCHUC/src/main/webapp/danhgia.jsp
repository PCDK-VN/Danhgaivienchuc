<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="MODEL.VienChuc" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%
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
    <title>Đánh Giá & Xếp Loại Viên Chức</title>
    <style>
        * { box-sizing: border-box; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
        body { margin: 0; padding: 0 0 40px 0; background-color: #f4f6f9; color: #333; }

        .navbar { background-color: #1a365d; color: white; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .nav-left { font-size: 20px; font-weight: 600; }
        .nav-right { display: flex; align-items: center; gap: 20px; }
        .btn-logout { background-color: transparent; color: white; border: 1px solid #cbd5e1; padding: 8px 16px; border-radius: 4px; text-decoration: none; font-size: 14px; transition: 0.2s; }
        .btn-logout:hover { background-color: #dc2626; border-color: #dc2626; }

        .container { max-width: 1100px; margin: 30px auto; background: #fff; padding: 30px 40px; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.05); border-top: 5px solid #1e3a8a; }

        .header-doc { text-align: center; margin-bottom: 25px; border-bottom: 2px solid #e2e8f0; padding-bottom: 20px;}
        .header-doc h2 { color: #1e3a8a; font-size: 22px; margin: 0 0 10px 0; text-transform: uppercase; }
        .header-doc p { color: #475569; font-size: 16px; margin: 0; font-weight: bold; }

        .section-heading { color: #1e3a8a; font-size: 18px; border-left: 4px solid #2563eb; padding-left: 10px; margin-bottom: 15px;}
        .data-table { width: 100%; border-collapse: collapse; margin-bottom: 30px; font-size: 14px; }
        .data-table th, .data-table td { border: 1px solid #cbd5e1; padding: 10px; vertical-align: middle; }
        .data-table th { background-color: #f1f5f9; color: #0f172a; text-align: center; font-weight: 600; }

        .text-center { text-align: center; }
        .col-plan { color: #2563eb; font-weight: bold; }
        .col-result { color: #059669; font-weight: bold; }

        .badge { padding: 5px 10px; border-radius: 4px; font-size: 12px; font-weight: bold; display: inline-block; }
        .badge-success { background-color: #d1fae5; color: #059669; border: 1px solid #34d399; }
        .badge-danger { background-color: #fee2e2; color: #dc2626; border: 1px solid #f87171; }
        .badge-warning { background-color: #fef3c7; color: #d97706; border: 1px solid #fcd34d; }

        .final-result-box { background-color: #f8fafc; border: 2px solid #cbd5e1; padding: 25px; border-radius: 8px; margin-top: 20px;}
        .result-row { display: flex; justify-content: space-between; margin-bottom: 15px; font-size: 16px; border-bottom: 1px dashed #cbd5e1; padding-bottom: 10px;}
        .result-row:last-child { border-bottom: none; margin-bottom: 0; padding-bottom: 0;}

        .score-highlight { font-size: 24px; font-weight: bold; color: #2563eb; }
        .rank-highlight { font-size: 24px; font-weight: bold; color: #dc2626; text-transform: uppercase; }

        .btn-print { background-color: #0f172a; color: white; border: none; padding: 10px 20px; font-size: 14px; font-weight: bold; border-radius: 4px; cursor: pointer; transition: 0.2s; float: right; margin-top: 20px;}
        .btn-print:hover { background-color: #334155; }

        .back-link { display: inline-block; margin-bottom: 20px; color: #2563eb; text-decoration: none; font-weight: bold; }
        .back-link:hover { text-decoration: underline; }
    </style>
</head>
<body>

<div class="navbar">
    <div class="nav-left">HỆ THỐNG ĐÁNH GIÁ VIÊN CHỨC</div>
    <div class="nav-right">
        <div><small>Xin chào,</small> <strong><%= vc.getHoten() %></strong></div>
        <a href="LogoutServlet" class="btn-logout">Đăng Xuất</a>
    </div>
</div>

<div class="container">
    <a href="index.jsp" class="back-link">← Quay lại Bảng điều khiển</a>

    <div class="header-doc">
        <h2>TỔNG HỢP ĐÁNH GIÁ VÀ XẾP LOẠI VIÊN CHỨC</h2>
        <p>Viên chức: <%= vc.getHoten() %> - Mã VC: <%= vc.getMsvc() %></p>
    </div>

    <h3 class="section-heading">I. Đối chiếu Kế Hoạch và Kết Quả Thực Hiện</h3>
    <table class="data-table">
        <thead>
        <tr>
            <th width="5%">STT</th>
            <th width="35%">Nội dung công việc</th>
            <th width="15%">Chỉ tiêu Kế Hoạch</th>
            <th width="15%">Kết quả Thực Tế</th>
            <th width="15%">Nhận xét đối chiếu</th>
            <th width="15%">Đánh giá</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${listCongViec}" var="cv" varStatus="loop">
            <tr>
                <td class="text-center">${loop.index + 1}</td>
                <td>${cv.congviec}</td>
                <td class="text-center col-plan">${cv.kehoachthuchien}</td>

                <td class="text-center col-result">
                    <c:out value="${empty cv.ketqua ? 'Chưa nhập' : cv.ketqua}" />
                </td>

                <td class="text-center">Hệ thống đối chiếu</td>
                <td class="text-center">
                    <c:choose>
                        <c:when test="${listTrangThai[loop.index] == 'Hoàn thành'}">
                            <span class="badge badge-success">Hoàn thành</span>
                        </c:when>
                        <c:when test="${listTrangThai[loop.index] == 'Không hoàn thành'}">
                            <span class="badge badge-danger">Không hoàn thành</span>
                        </c:when>
                        <c:otherwise>
                            <span class="badge badge-warning">Chưa báo cáo</span>
                        </c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>

        <c:if test="${empty listCongViec}">
            <tr>
                <td colspan="6" style="text-align: center; padding: 20px; color: #64748b;">
                    <em>Không có dữ liệu công việc để đối chiếu.</em>
                </td>
            </tr>
        </c:if>
        </tbody>
    </table>

    <h3 class="section-heading">II. Kết Quả Chấm Điểm & Xếp Loại Chuyên Môn</h3>
    <div class="final-result-box">
        <div class="result-row">
            <span>Tổng điểm đánh giá đạt được (A + B + C):</span>
            <span class="score-highlight">
                <c:out value="${phieu != null ? phieu.tongDiem : 0}" /> Điểm
            </span>
        </div>

        <div class="result-row" style="margin-top: 15px; align-items: center;">
            <span style="font-size: 18px; font-weight: bold;">* KẾT QUẢ ĐÁNH GIÁ, XẾP LOẠI CUỐI CÙNG:</span>
            <span class="rank-highlight">
                <c:out value="${phieu != null ? phieu.xepLoai : 'Chưa có dữ liệu chấm điểm'}" />
            </span>
        </div>
    </div>

    <button class="btn-print" onclick="window.print()">🖨️ In Phiếu Đánh Giá</button>
    <div style="clear: both;"></div>
</div>

</body>
</html>