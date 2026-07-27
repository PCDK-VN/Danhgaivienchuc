package CONTROLLER;

import MODEL.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "DanhGiaServlet", value = "/DanhGiaServlet")
public class DanhGiaServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        VienChuc vc = (VienChuc) request.getSession().getAttribute("acc");
        if(vc == null) { response.sendRedirect("login.jsp"); return; }

        // Bổ sung lấy năm học
        String namhoc = request.getParameter("namhoc");
        if (namhoc == null || namhoc.isEmpty()) {
            namhoc = "2026-2027/HK1";
        }

        // Đã sửa: Truyền đủ 2 tham số
        List<ChiTietKeHoach> list = new KeHoachDAO().getDanhSachCongViec(vc.getMsvc(), namhoc);

        List<String> listTrangThai = new ArrayList<>();
        for (ChiTietKeHoach cv : list) {
            try {
                float kh = Float.parseFloat(cv.getKehoachthuchien().replaceAll("[^0-9.]", ""));
                float kq = Float.parseFloat(cv.getKetqua().replaceAll("[^0-9.]", ""));
                if (kq >= kh) listTrangThai.add("Hoàn thành");
                else listTrangThai.add("Không hoàn thành");
            } catch (Exception e) {
                listTrangThai.add("Chưa báo cáo");
            }
        }

        PhieuDanhGia phieu = new ChamDiemDAO().getPhieuDanhGia(vc.getMsvc());

        request.setAttribute("listCongViec", list);
        request.setAttribute("listTrangThai", listTrangThai);
        request.setAttribute("phieu", phieu);
        request.setAttribute("selectedNamHoc", namhoc);
        request.getRequestDispatcher("danhgia.jsp").forward(request, response);
    }
}