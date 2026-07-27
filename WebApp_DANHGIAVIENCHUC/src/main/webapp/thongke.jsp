<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Bảng Thống Kê Đánh Giá</title>
    <style>
        * { box-sizing: border-box; font-family: 'Times New Roman', Times, serif; }
        body { background-color: #f4f6f9; padding: 20px; }
        .container { max-width: 1000px; margin: 0 auto; background: #fff; padding: 30px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.05); }
        .title-header { text-align: center; font-weight: bold; margin-bottom: 25px; }
        .title-header h2 { margin: 0 0 10px 0; text-transform: uppercase; }

        .table-data { width: 100%; border-collapse: collapse; font-size: 16px; }
        .table-data th, .table-data td { border: 1px solid #000; padding: 10px; vertical-align: middle; }
        .table-data th { text-align: center; font-weight: bold; background-color: #f8fafc; }
        .text-center { text-align: center; }
        .bold { font-weight: bold; }

        .top-controls { display: flex; justify-content: space-between; margin-bottom: 20px; }
        .btn-action { text-decoration: none; padding: 8px 16px; background: #2563eb; color: white; border-radius: 4px; border: none; cursor: pointer; font-family: sans-serif; font-size: 14px;}
        .filter-form select { padding: 6px; font-size: 15px; }
    </style>
</head>
<body>

<div class="container">
    <div class="top-controls">
        <a href="index.jsp" class="btn-action">← Về trang chủ</a>
        <button class="btn-action" onclick="window.print()" style="background: #0f172a;">🖨️ In Thống Kê</button>
    </div>

    <div class="title-header">
        <h2>BẢNG THỐNG KÊ KẾT QUẢ ĐÁNH GIÁ, XẾP LOẠI VIÊN CHỨC THEO ĐƠN VỊ</h2>
        <form action="ThongKeServlet" method="GET" class="filter-form">
            NĂM HỌC:
            <select name="namhoc" onchange="this.form.submit()">
                <option value="2025-2026" ${namHoc == '2025-2026' ? 'selected' : ''}>2025-2026</option>
                <option value="2026-2027" ${namHoc == '2026-2027' ? 'selected' : ''}>2026-2027</option>
            </select>
        </form>
    </div>

    <table class="table-data">
        <thead>
        <tr>
            <th width="5%">STT</th>
            <th width="35%">ĐƠN VỊ</th>
            <th width="12%">HOÀN THÀNH<br>XUẤT SẮC</th>
            <th width="12%">HOÀN THÀNH<br>TỐT</th>
            <th width="12%">HOÀN THÀNH</th>
            <th width="12%">KHÔNG<br>HOÀN THÀNH</th>
            <th width="12%">GHI CHÚ</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${listThongKe}" var="item" varStatus="loop">
            <tr>
                <td class="text-center">${loop.index + 1}</td>
                <td>${item.tenDonVi}</td>
                <td class="text-center">${item.htXuatSac}</td>
                <td class="text-center">${item.htTot}</td>
                <td class="text-center">${item.hoanThanh}</td>
                <td class="text-center">${item.khongHoanThanh}</td>
                <td>${item.ghiChu}</td>
            </tr>
        </c:forEach>
        <!-- DÒNG TỔNG CỘNG THEO YÊU CẦU -->
        <tr>
            <td colspan="2" class="text-center bold">TỔNG CỘNG</td>
            <td class="text-center bold">${tongHTXS}</td>
            <td class="text-center bold">${tongHTT}</td>
            <td class="text-center bold">${tongHT}</td>
            <td class="text-center bold">${tongKHT}</td>
            <td></td>
        </tr>
        </tbody>
    </table>
</div>

</body>
</html>