package CONTROLLER;

import MODEL.ChamDiemDAO;
import MODEL.VienChuc;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "SaveChamDiemServlet", value = "/SaveChamDiemServlet")
public class SaveChamDiemServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // 1. Kiểm tra xem ai đang đăng nhập
        HttpSession session = request.getSession();
        VienChuc vc = (VienChuc) session.getAttribute("acc");
        if (vc == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            // 2. Hứng điểm từ form HTML
            float a1 = Float.parseFloat(request.getParameter("diem_A1"));
            float a2 = Float.parseFloat(request.getParameter("diem_A2"));
            float a3 = Float.parseFloat(request.getParameter("diem_A3"));
            float a4 = Float.parseFloat(request.getParameter("diem_A4"));

            float b1 = Float.parseFloat(request.getParameter("diem_B1"));
            float b2_1 = Float.parseFloat(request.getParameter("diem_B2_1"));
            float b2_2 = Float.parseFloat(request.getParameter("diem_B2_2"));
            float b2_3 = Float.parseFloat(request.getParameter("diem_B2_3"));
            float b2_4 = Float.parseFloat(request.getParameter("diem_B2_4"));

            float c = Float.parseFloat(request.getParameter("diem_C"));

            // 3. Tính tổng điểm và xét mức xếp loại (Tính lại ở backend cho chắc ăn)
            float total = a1 + a2 + a3 + a4 + b1 + b2_1 + b2_2 + b2_3 + b2_4 + c;
            boolean duDieuKienXuatSac = (a1 > 0 && a2 > 0 && a3 > 0 && a4 > 0) && (b2_1 == 30 && b2_2 == 20 && b2_3 == 10);

            String xepLoai = "";
            if (total > 90) {
                xepLoai = duDieuKienXuatSac ? "Hoàn thành xuất sắc nhiệm vụ" : "Hoàn thành tốt nhiệm vụ";
            } else if (total > 80 && total <= 90) {
                xepLoai = "Hoàn thành tốt nhiệm vụ";
            } else if (total > 70 && total <= 80) {
                xepLoai = "Hoàn thành nhiệm vụ";
            } else {
                xepLoai = "Không hoàn thành nhiệm vụ";
            }

            // 4. Gọi DAO để tống dữ liệu vào Database
            ChamDiemDAO dao = new ChamDiemDAO();
            boolean isSuccess = dao.luuDiemDanhGia(vc.getMsvc(), a1, a2, a3, a4, b1, b2_1, b2_2, b2_3, b2_4, c, total, xepLoai);

            // 5. Nếu lưu thành công thì đá văng về trang chủ
            if (isSuccess) {
                response.sendRedirect("index.jsp");
            } else {
                response.getWriter().println("Lỗi: Không thể lưu dữ liệu vào Database!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Lỗi xử lý số liệu: " + e.getMessage());
        }
    }
}