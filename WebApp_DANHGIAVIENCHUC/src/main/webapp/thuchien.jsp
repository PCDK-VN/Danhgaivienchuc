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
    <title>Cập Nhật Kết Quả Thực Hiện</title>
    <style>
        * { box-sizing: border-box; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
        body { margin: 0; padding: 20px; background-color: #f4f6f9; color: #333; }

        .container { background: #fff; padding: 20px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.05); }
        .header-title { text-align: center; color: #1e3a8a; text-transform: uppercase; margin-bottom: 5px; }
        .user-info { text-align: right; font-style: italic; color: #555; margin-bottom: 20px; font-size: 14px; padding-bottom: 10px; border-bottom: 2px solid #2563eb; }

        .plan-table { width: 100%; border-collapse: collapse; font-size: 14px; }
        .plan-table th, .plan-table td { border: 1px solid #dcdde1; padding: 10px; vertical-align: middle; }
        .plan-table th { background-color: #1e3a8a; color: white; text-align: center; font-weight: 600; }
        .plan-table tr:nth-child(even) { background-color: #f8f9fa; }
        .plan-table tr:hover { background-color: #e1effe; }

        /* Cột dữ liệu cố định (chỉ đọc) */
        .readonly-text { color: #2d3436; font-weight: 500; }
        .plan-target { color: #0984e3; font-weight: bold; text-align: center; }

        .plan-table input[type="text"] { width: 100%; padding: 8px; border: 1px solid #ccc; border-radius: 4px; }
        .plan-table input[type="text"]:focus { border-color: #2563eb; outline: none; box-shadow: 0 0 4px rgba(37,99,235,0.2); }

        .text-center { text-align: center; }

        .btn { padding: 8px 12px; border: none; border-radius: 4px; cursor: pointer; color: white; font-size: 13px; font-weight: bold; transition: background-color 0.2s;}
        .btn-save { background-color: #20bf6b; width: 100%; }
        .btn-save:hover { background-color: #1b9e59; }

        .back-link { display: inline-block; margin-bottom: 15px; color: #2563eb; text-decoration: none; font-weight: bold; }
        .back-link:hover { text-decoration: underline; }
    </style>
</head>
<body>

<div class="container">
    <a href="index.jsp" class="back-link">← Quay lại Bảng điều khiển</a>

    <h2 class="header-title">Hệ Thống Đánh Giá Xếp Loại Viên Chức</h2>
    <h3 style="text-align: center; margin-top: 0; color: #1e3a8a;">BÁO CÁO KẾT QUẢ THỰC HIỆN CÔNG TÁC</h3>

    <div class="user-info">
        Viên chức: <strong><%= vc.getHoten() %></strong> - Chức vụ: <strong><%= vc.getMschucvu() %></strong> - Năm học: 2026-2027
    </div>

    <form action="SaveThucHienServlet" method="POST">
        <table class="plan-table">
            <thead>
            <tr>
                <th width="4%">STT</th>
                <th width="6%">Mục</th>
                <th width="25%">Nội dung công việc (Đã duyệt)</th>
                <th width="10%">Chỉ tiêu KH</th>
                <th width="20%">Kết quả đạt được</th>
                <th width="20%">Minh chứng (Link/File)</th>
                <th width="15%">Thao tác</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${listThucHien}" var="cv" varStatus="loop">
                <tr>
                    <td class="text-center">${loop.index + 1}</td>
                    <td class="text-center"><strong>${cv.muc}</strong></td>

                    <td class="readonly-text">${cv.congviec}</td>
                    <td class="plan-target">${cv.chitieu}</td>

                    <td>
                        <input type="text" name="ketqua_${cv.id}" value="${cv.ketqua}" placeholder="Nhập kết quả thực tế...">
                    </td>
                    <td>
                        <input type="text" name="minhchung_${cv.id}" value="${cv.minhchung}" placeholder="Dán link Google Drive/Minh chứng...">
                    </td>

                    <td class="text-center">
                        <button type="button" class="btn btn-save">Lưu Báo Cáo</button>
                    </td>
                </tr>
            </c:forEach>

            <c:if test="${empty listThucHien}">
                <tr>
                    <td colspan="7" style="text-align: center; padding: 25px; color: #64748b;">
                        <em>Bạn chưa có công việc nào được duyệt trong kế hoạch để báo cáo kết quả.</em>
                    </td>
                </tr>
            </c:if>

            </tbody>
        </table>
    </form>
</div>

</body>
</html>