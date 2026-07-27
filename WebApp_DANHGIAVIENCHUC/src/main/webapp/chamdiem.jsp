<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="MODEL.VienChuc" %>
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
    <title>Chấm Điểm Cá Nhân - Hệ Thống Đánh Giá</title>
    <style>
        * { box-sizing: border-box; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
        body { margin: 0; padding: 0 0 40px 0; background-color: #f4f6f9; color: #333; }

        /* NAVBAR */
        .navbar { background-color: #1a365d; color: white; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .nav-left { font-size: 20px; font-weight: 600; }
        .nav-right { display: flex; align-items: center; gap: 20px; }
        .btn-logout { background-color: transparent; color: white; border: 1px solid #cbd5e1; padding: 8px 16px; border-radius: 4px; text-decoration: none; font-size: 14px; transition: 0.2s; }
        .btn-logout:hover { background-color: #dc2626; border-color: #dc2626; }

        /* NỘI DUNG CHÍNH */
        .container { max-width: 1000px; margin: 30px auto; background: #fff; padding: 30px 40px; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.05); border-top: 5px solid #1e3a8a; }

        .header-doc { text-align: center; margin-bottom: 30px; }
        .header-doc h2 { color: #1e3a8a; font-size: 20px; margin: 0 0 10px 0; text-transform: uppercase; }
        .header-doc h3 { color: #475569; font-size: 16px; margin: 0; font-weight: 500; }

        .user-info-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 15px; background-color: #f8fafc; padding: 20px; border-radius: 6px; border: 1px solid #e2e8f0; margin-bottom: 30px; }
        .user-info-grid div { font-size: 15px; }

        /* BẢNG CHẤM ĐIỂM */
        .score-table { width: 100%; border-collapse: collapse; margin-bottom: 20px; font-size: 14px; }
        .score-table th, .score-table td { border: 1px solid #cbd5e1; padding: 12px; vertical-align: middle; }
        .score-table th { background-color: #1e3a8a; color: white; text-align: center; font-weight: 600; }

        .section-title { background-color: #f1f5f9; font-weight: bold; color: #0f172a; }
        .item-title { font-weight: 600; color: #1e40af; }

        .text-center { text-align: center; }
        .score-input { width: 80px; padding: 8px; text-align: center; border: 1px solid #94a3b8; border-radius: 4px; font-weight: bold; color: #2563eb; }
        .score-input:focus { border-color: #2563eb; outline: none; box-shadow: 0 0 0 2px rgba(37,99,235,0.2); }

        /* KHU VỰC GHI CHÚ */
        .note-box { background-color: #fffbeb; border-left: 4px solid #f59e0b; padding: 15px 20px; margin-bottom: 30px; border-radius: 4px; font-size: 14.5px; color: #451a03; line-height: 1.6;}
        .note-box h4 { margin: 0 0 8px 0; color: #b45309; font-size: 16px; }
        .note-box ul { margin: 5px 0 0 0; padding-left: 20px; }
        .note-box li { margin-bottom: 4px; }

        /* KẾT QUẢ TỔNG HỢP */
        .result-box { background-color: #eff6ff; border: 1px dashed #3b82f6; padding: 20px; border-radius: 6px; text-align: center; margin-bottom: 30px; }
        .result-box h3 { margin: 0 0 10px 0; color: #1e3a8a; }
        .total-score { font-size: 32px; font-weight: bold; color: #dc2626; margin: 10px 0; }
        .classification { font-size: 18px; font-weight: bold; color: #059669; }

        .btn-submit { background-color: #2563eb; color: white; border: none; padding: 12px 30px; font-size: 16px; font-weight: bold; border-radius: 6px; cursor: pointer; width: 100%; transition: 0.2s; }
        .btn-submit:hover { background-color: #1d4ed8; }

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
        <h2>BẢNG ĐIỂM ĐÁNH GIÁ, XẾP LOẠI CHẤT LƯỢNG VIÊN CHỨC NĂM HỌC 2026-2027</h2>
        <h3>(Dành cho giảng viên, trợ giảng)</h3>
    </div>

    <div class="user-info-grid">
        <div><strong>Họ và tên:</strong> <%= vc.getHoten() %></div>
        <div><strong>Mã viên chức:</strong> <%= vc.getMsvc() %></div>
        <div><strong>Đơn vị công tác:</strong> Trường Đại học Đồng Tháp</div>
        <div><strong>Chức danh:</strong> <%= vc.getMschucvu() %></div>
    </div>

    <form action="SaveChamDiemServlet" method="POST">
        <table class="score-table">
            <thead>
            <tr>
                <th width="5%">TT</th>
                <th width="65%">Nội dung, tiêu chí đánh giá</th>
                <th width="15%">Điểm quy định</th>
                <th width="15%">Cá nhân tự chấm</th>
            </tr>
            </thead>
            <tbody>
            <tr>
                <td colspan="4" class="section-title">A. TIÊU CHÍ CHUNG (Tối đa 20 điểm)</td>
            </tr>
            <tr>
                <td class="text-center">I</td>
                <td><span class="item-title">Chính trị tư tưởng:</span> Chấp hành chủ trương, đường lối, nghị quyết...</td>
                <td class="text-center">5</td>
                <td class="text-center"><input type="number" name="diem_A1" id="diem_A1" class="score-input" min="0" max="5" value="0" onchange="calculateTotal()"></td>
            </tr>
            <tr>
                <td class="text-center">II</td>
                <td><span class="item-title">Đạo đức, lối sống:</span> Không tham nhũng, lãng phí, có tinh thần đoàn kết...</td>
                <td class="text-center">5</td>
                <td class="text-center"><input type="number" name="diem_A2" id="diem_A2" class="score-input" min="0" max="5" value="0" onchange="calculateTotal()"></td>
            </tr>
            <tr>
                <td class="text-center">III</td>
                <td><span class="item-title">Tác phong, lề lối làm việc:</span> Trách nhiệm, khoa học, lề lối chuẩn mực...</td>
                <td class="text-center">5</td>
                <td class="text-center"><input type="number" name="diem_A3" id="diem_A3" class="score-input" min="0" max="5" value="0" onchange="calculateTotal()"></td>
            </tr>
            <tr>
                <td class="text-center">IV</td>
                <td><span class="item-title">Ý thức tổ chức kỷ luật:</span> Chấp hành phân công, đúng giờ, báo cáo trung thực...</td>
                <td class="text-center">5</td>
                <td class="text-center"><input type="number" name="diem_A4" id="diem_A4" class="score-input" min="0" max="5" value="0" onchange="calculateTotal()"></td>
            </tr>

            <tr>
                <td colspan="4" class="section-title">B. TIÊU CHÍ CỤ THỂ (Tối đa 80 điểm)</td>
            </tr>
            <tr>
                <td class="text-center">I</td>
                <td><span class="item-title">Năng lực và kỹ năng:</span> Tổ chức thực hiện nhiệm vụ, ứng dụng CNTT...</td>
                <td class="text-center">10</td>
                <td class="text-center"><input type="number" name="diem_B1" class="score-input" min="0" max="10" value="0" onchange="calculateTotal()"></td>
            </tr>
            <tr>
                <td class="text-center">II</td>
                <td><span class="item-title">Kết quả thực hiện nhiệm vụ giảng viên:</span></td>
                <td class="text-center">70</td>
                <td class="text-center"></td>
            </tr>
            <tr>
                <td class="text-center">1</td>
                <td>Nhiệm vụ giảng dạy (Định mức, dự giờ, sinh viên đánh giá, chấm điểm)</td>
                <td class="text-center">30</td>
                <td class="text-center"><input type="number" name="diem_B2_1" id="diem_B2_1" class="score-input" min="0" max="30" value="0" onchange="calculateTotal()"></td>
            </tr>
            <tr>
                <td class="text-center">2</td>
                <td>Nhiệm vụ Nghiên cứu khoa học</td>
                <td class="text-center">20</td>
                <td class="text-center"><input type="number" name="diem_B2_2" id="diem_B2_2" class="score-input" min="0" max="20" value="0" onchange="calculateTotal()"></td>
            </tr>
            <tr>
                <td class="text-center">3</td>
                <td>Nhiệm vụ Phục vụ cộng đồng</td>
                <td class="text-center">10</td>
                <td class="text-center"><input type="number" name="diem_B2_3" id="diem_B2_3" class="score-input" min="0" max="10" value="0" onchange="calculateTotal()"></td>
            </tr>
            <tr>
                <td class="text-center">4</td>
                <td>Nhiệm vụ khác (Hành chính khoa, họp bộ môn, hỗ trợ đồng nghiệp)</td>
                <td class="text-center">10</td>
                <td class="text-center"><input type="number" name="diem_B2_4" class="score-input" min="0" max="10" value="0" onchange="calculateTotal()"></td>
            </tr>

            <tr>
                <td colspan="4" class="section-title">C. ĐIỂM THƯỞNG (Nhiệm vụ hoàn thành xuất sắc)</td>
            </tr>
            <tr>
                <td class="text-center">+</td>
                <td>Các thành tích vượt trội (Sáng kiến, Đề tài cấp Bộ/Tỉnh, Bài báo WoS/Scopus, Hướng dẫn SV NCKH...)</td>
                <td class="text-center">Không giới hạn</td>
                <td class="text-center"><input type="number" name="diem_C" class="score-input" min="0" value="0" onchange="calculateTotal()"></td>
            </tr>
            </tbody>
        </table>

        <div class="note-box">
            <h4>📌 Quy định điều kiện xếp loại:</h4>
            <strong>* Tổng điểm đánh giá đạt được:</strong> Trên 90 điểm ➔ HTXSNV; Từ trên 80-90 điểm ➔ HTTNV; Từ trên 70-80 điểm ➔ HTNV; Từ 70 điểm trở xuống ➔ KHTNV.<br>
            <strong>* Trong đó, Viên chức được xếp loại Hoàn thành xuất sắc nhiệm vụ (HTXSNV) bắt buộc phải đảm bảo:</strong>
            <ul>
                <li><strong>Mục A - Tiêu chí chung:</strong> Không có mục nào bị điểm 0.</li>
                <li><strong>Mục B - Tiêu chí cụ thể:</strong> Phần II (Kết quả thực hiện nhiệm vụ giảng viên) mục 1, 2, 3 phải đạt điểm tuyệt đối.</li>
            </ul>
        </div>

        <div class="result-box">
            <h3>TỔNG ĐIỂM ĐÁNH GIÁ (A + B + C)</h3>
            <div class="total-score" id="display-total">0</div>
            <div>Mức xếp loại dự kiến: <span class="classification" id="display-rank">Không hoàn thành nhiệm vụ</span></div>
        </div>

        <button type="submit" class="btn-submit">Lưu Kết Quả Đánh Giá</button>
    </form>
</div>

<script>
    function calculateTotal() {
        let total = 0;
        const inputs = document.querySelectorAll('.score-input');
        inputs.forEach(input => {
            total += parseFloat(input.value) || 0;
        });

        document.getElementById('display-total').innerText = total;

        // Bốc tách điểm cụ thể để kiểm tra điều kiện khống chế
        let a1 = parseFloat(document.getElementById('diem_A1').value) || 0;
        let a2 = parseFloat(document.getElementById('diem_A2').value) || 0;
        let a3 = parseFloat(document.getElementById('diem_A3').value) || 0;
        let a4 = parseFloat(document.getElementById('diem_A4').value) || 0;

        let b2_1 = parseFloat(document.getElementById('diem_B2_1').value) || 0;
        let b2_2 = parseFloat(document.getElementById('diem_B2_2').value) || 0;
        let b2_3 = parseFloat(document.getElementById('diem_B2_3').value) || 0;

        // Biến xác nhận đủ điều kiện "Cứng" để được Xuất sắc
        let duDieuKienXuatSac = (a1 > 0 && a2 > 0 && a3 > 0 && a4 > 0) &&
            (b2_1 === 30 && b2_2 === 20 && b2_3 === 10);

        let rankText = "";
        let rankColor = "";

        if (total > 90) {
            if (duDieuKienXuatSac) {
                rankText = "Hoàn thành xuất sắc nhiệm vụ (HTXSNV)";
                rankColor = "#059669"; // Xanh lá
            } else {
                rankText = "Hoàn thành tốt nhiệm vụ (HTTNV) - Bị hạ bậc do thiếu điều kiện phụ";
                rankColor = "#2563eb"; // Xanh dương
            }
        } else if (total > 80 && total <= 90) {
            rankText = "Hoàn thành tốt nhiệm vụ (HTTNV)";
            rankColor = "#2563eb";
        } else if (total > 70 && total <= 80) {
            rankText = "Hoàn thành nhiệm vụ (HTNV)";
            rankColor = "#d97706"; // Vàng cam
        } else {
            rankText = "Không hoàn thành nhiệm vụ (KHTNV)";
            rankColor = "#dc2626"; // Đỏ
        }

        const rankElement = document.getElementById('display-rank');
        rankElement.innerText = rankText;
        rankElement.style.color = rankColor;
    }
</script>

</body>
</html>