<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Tổng Hợp Đánh Giá</title>
    <style>
        * { box-sizing: border-box; font-family: 'Segoe UI', Tahoma, sans-serif; }
        body { background-color: #f4f6f9; padding: 20px; }
        .container { background: #fff; padding: 25px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.05); }
        .title-header { text-align: center; color: #1e3a8a; font-weight: bold; margin-bottom: 20px; text-transform: uppercase; }
        .table-data { width: 100%; border-collapse: collapse; margin-top: 15px; font-size: 13px; }
        .table-data th, .table-data td { border: 1px solid #cbd5e1; padding: 10px 5px; vertical-align: middle; }
        .table-data th { background-color: #1e3a8a; color: white; text-align: center; }
        .text-center { text-align: center; }
        .bold { font-weight: bold; }
        .btn-print { padding: 8px 16px; background: #0f172a; color: white; border: none; border-radius: 4px; cursor: pointer; float: right; margin-bottom: 10px;}
    </style>
</head>
<body>

<div class="container">
    <a href="index.jsp" style="text-decoration: none; color: #2563eb; font-weight: bold;">← Về trang chủ</a>
    <button class="btn-print" onclick="window.print()">🖨️ In Bảng Tổng Hợp</button>
    <div style="clear: both;"></div>

    <div class="title-header">
        <h2 style="margin:0;">BẢNG TỔNG HỢP KẾT QUẢ ĐÁNH GIÁ, XẾP LOẠI VIÊN CHỨC</h2>
        <p style="margin-top: 5px; color: #475569;">NĂM HỌC: ${namHoc}</p>
    </div>

    <table class="table-data">
        <thead>
        <tr>
            <th width="3%">STT</th>
            <th width="15%">HỌ TÊN</th>
            <th width="12%">ĐƠN VỊ</th>
            <th width="10%">CHỨC VỤ</th>
            <th width="10%">KH GIẢNG DẠY</th>
            <th width="10%">TH GIẢNG DẠY</th>
            <th width="10%">KH NCKH</th>
            <th width="10%">TH NCKH</th>
            <th width="8%">CHẤM ĐIỂM</th>
            <th width="12%">XẾP LOẠI</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${danhSach}" var="item" varStatus="loop">
            <tr>
                <td class="text-center">${loop.index + 1}</td>
                <td class="bold">${item.hoTen}</td>
                <td>${item.donVi}</td>
                <td class="text-center">${item.chucVu}</td>
                <td class="text-center">${item.khGiangDay}</td>
                <td class="text-center">${item.thGiangDay}</td>
                <td class="text-center">${item.khNckh}</td>
                <td class="text-center">${item.thNckh}</td>
                <td class="text-center bold" style="color: #2563eb;">${item.chamDiem}</td>
                <td class="text-center bold" style="color: #dc2626;">${item.xepLoai}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>