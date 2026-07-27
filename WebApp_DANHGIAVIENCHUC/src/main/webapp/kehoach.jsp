<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="MODEL.VienChuc" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%
    VienChuc vc = (VienChuc) session.getAttribute("acc");
    if (vc == null) { response.sendRedirect("login.jsp"); return; }
%>
<c:set var="currentNamHoc" value="${not empty param.namhoc ? param.namhoc : '2026-2027/HK1'}" />

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Kế Hoạch Công Tác Viên Chức</title>
    <style>
        * { box-sizing: border-box; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
        body { margin: 0; padding: 20px; background-color: #f4f6f9; color: #333; }
        .container { background: #fff; padding: 20px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.05); }
        .header-title { text-align: center; color: #1e3a8a; text-transform: uppercase; margin-bottom: 5px; }
        .back-link { display: inline-block; margin-bottom: 15px; color: #2563eb; text-decoration: none; font-weight: bold; }
        .back-link:hover { text-decoration: underline; }
        .top-control { display: flex; justify-content: space-between; align-items: flex-end; margin-bottom: 20px; padding-bottom: 10px; border-bottom: 2px solid #2563eb; }
        .user-info { font-style: italic; color: #555; font-size: 14px; }
        .filter-box { background: #e1effe; padding: 10px 15px; border-radius: 6px; border: 1px solid #bfdbfe; }
        .filter-box select { padding: 6px; border-radius: 4px; border: 1px solid #2563eb; font-weight: bold; color: #1e3a8a; outline: none; cursor: pointer;}
        .plan-table { width: 100%; border-collapse: collapse; font-size: 14px; }
        .plan-table th, .plan-table td { border: 1px solid #dcdde1; padding: 8px; vertical-align: middle; }
        .plan-table th { background-color: #1e3a8a; color: white; text-align: center; font-weight: 600; }
        .plan-table tr:nth-child(even) { background-color: #f8f9fa; }
        .plan-table input[type="text"] { width: 100%; padding: 6px; border: 1px solid #ccc; border-radius: 4px; }
        .text-center { text-align: center; }
        .btn-update { background-color: #2bcbba; padding: 6px 16px; border: none; border-radius: 4px; cursor: pointer; color: white; font-weight: bold; }
        .btn-update:hover { filter: brightness(90%); }

        .empty-state { text-align: center; padding: 50px 20px; border: 2px dashed #cbd5e1; border-radius: 8px; background-color: #f8fafc; margin-top: 20px;}
        .empty-state p { color: #64748b; font-size: 16px; margin-bottom: 20px;}
        .btn-create { background-color: #10b981; color: white; padding: 12px 24px; font-size: 16px; font-weight: bold; text-decoration: none; border-radius: 6px; transition: 0.3s; display: inline-block;}
        .btn-create:hover { background-color: #059669; transform: translateY(-2px); box-shadow: 0 4px 6px rgba(16, 185, 129, 0.3);}
    </style>
</head>
<body>

<div class="container">
    <a href="index.jsp" class="back-link">← Quay lại Bảng điều khiển</a>

    <h2 class="header-title">HỆ THỐNG ĐÁNH GIÁ XẾP LOẠI VIÊN CHỨC</h2>
    <h3 style="text-align: center; margin-top: 0; color: #1e3a8a;">KẾ HOẠCH CÔNG TÁC CỦA VIÊN CHỨC</h3>

    <div class="top-control">
        <div class="user-info">
            Viên chức: <strong><%= vc.getHoten() %></strong> - Chức vụ: <strong><%= vc.getMschucvu() %></strong>
        </div>
        <div class="filter-box">
            <label for="namhoc"><strong>Học kỳ/Năm học: </strong></label>
            <select id="namhoc" name="namhoc" onchange="location.href='KeHoachServlet?namhoc=' + this.value;">
                <option value="2026-2027/HK1" ${currentNamHoc == '2026-2027/HK1' ? 'selected' : ''}>Học kỳ 1 (2026-2027)</option>
                <option value="2025-2026/HK2" ${currentNamHoc == '2025-2026/HK2' ? 'selected' : ''}>Học kỳ 2 (2025-2026)</option>
                <option value="2025-2026/HK1" ${currentNamHoc == '2025-2026/HK1' ? 'selected' : ''}>Học kỳ 1 (2025-2026)</option>
            </select>
        </div>
    </div>

    <!-- KIỂM TRA NẾU CHƯA CÓ KẾ HOẠCH -> HIỆN NÚT BẤM -->
    <c:choose>
        <c:when test="${chuaCoKeHoach}">
            <div class="empty-state">
                <p>Bạn chưa khởi tạo kế hoạch công tác cho <strong>${currentNamHoc}</strong>.</p>
                <a href="KeHoachServlet?namhoc=${currentNamHoc}&action=create" class="btn-create">
                    ➕ Thêm Kế Hoạch Cho Học Kỳ Này
                </a>
            </div>
        </c:when>

        <c:otherwise>
            <!-- NẾU ĐÃ CÓ KẾ HOẠCH -> HIỆN BẢNG NHẬP LIỆU -->
            <div id="hiddenForms" style="display: none;">
                <c:forEach items="${listPlan}" var="p">
                    <form id="form_${p.id}" action="UpdatePlanServlet" method="post">
                        <input type="hidden" name="id" value="${p.id}">
                        <input type="hidden" name="namhoc" value="${currentNamHoc}">
                        <input type="hidden" name="muc" value="${p.muc}">
                        <input type="hidden" name="congviec" value="${p.congviec}">
                    </form>
                </c:forEach>
            </div>

            <table class="plan-table" id="planTable">
                <thead>
                <tr>
                    <th style="width: 4%;">STT</th>
                    <th style="width: 6%;">Mục</th>
                    <th style="width: 20%;">Công việc</th>
                    <th style="width: 15%;">Kế hoạch</th>
                    <th style="width: 10%;">Chỉ tiêu</th>
                    <th style="width: 10%;">Thời gian</th>
                    <th style="width: 15%;">Sản phẩm</th>
                    <th style="width: 10%;">Ghi chú</th>
                    <th style="width: 5%;">KT</th>
                    <th style="width: 5%;">Thao tác</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${listPlan}" var="p" varStatus="loop">
                    <tr>
                        <td class="text-center"><strong>${loop.index + 1}</strong></td>
                        <td class="text-center"><strong>${p.muc}</strong></td>
                        <td><strong>${p.congviec}</strong></td>

                        <td><input form="form_${p.id}" type="text" name="kehoachthuchien" value="${p.kehoachthuchien}"></td>
                        <td><input form="form_${p.id}" type="text" name="chitieu" value="${p.chitieu}"></td>
                        <td><input form="form_${p.id}" type="text" name="thoigiankh" value="${p.thoigiankh}"></td>
                        <td><input form="form_${p.id}" type="text" name="sanphamkh" value="${p.sanphamkh}"></td>
                        <td><input form="form_${p.id}" type="text" name="ghichu" value="${p.ghichu}"></td>
                        <td class="text-center">
                            <input form="form_${p.id}" type="checkbox" name="kiemtra" value="1" ${p.kiemtra == '1' ? 'checked' : ''}>
                        </td>
                        <td class="text-center">
                            <button form="form_${p.id}" type="submit" class="btn-update">Lưu</button>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

</div>

</body>
</html>