package CONTROLLER;

import MODEL.DanhGiaDAO;
import MODEL.TongHopDanhGia;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "TongHopServlet", value = "/TongHopServlet")
public class TongHopServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String namHoc = request.getParameter("namhoc");
        if (namHoc == null || namHoc.isEmpty()) {
            namHoc = "2026-2027"; // Giá trị mặc định
        }

        DanhGiaDAO dao = new DanhGiaDAO();
        List<TongHopDanhGia> danhSach = dao.layBaoCaoTongHop(namHoc);

        request.setAttribute("danhSach", danhSach);
        request.setAttribute("namHoc", namHoc);
        request.getRequestDispatcher("tonghop.jsp").forward(request, response);
    }
}