package CONTROLLER;

import MODEL.DanhGiaDAO;
import MODEL.ThongKeDonVi;
import MODEL.VienChuc;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ThongKeServlet", value = "/ThongKeServlet")
public class ThongKeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        VienChuc vc = (VienChuc) request.getSession().getAttribute("acc");
        if(vc == null) { response.sendRedirect("login.jsp"); return; }

        String namHoc = request.getParameter("namhoc");
        if (namHoc == null || namHoc.isEmpty()) {
            namHoc = "2026-2027";
        }

        DanhGiaDAO dao = new DanhGiaDAO();
        List<ThongKeDonVi> listThongKe = dao.getThongKeTheoDonVi(namHoc);

        // Tính tổng cộng cho dòng cuối cùng
        int tongHTXS = 0, tongHTT = 0, tongHT = 0, tongKHT = 0;
        for (ThongKeDonVi tk : listThongKe) {
            tongHTXS += tk.getHtXuatSac();
            tongHTT += tk.getHtTot();
            tongHT += tk.getHoanThanh();
            tongKHT += tk.getKhongHoanThanh();
        }

        request.setAttribute("listThongKe", listThongKe);
        request.setAttribute("tongHTXS", tongHTXS);
        request.setAttribute("tongHTT", tongHTT);
        request.setAttribute("tongHT", tongHT);
        request.setAttribute("tongKHT", tongKHT);
        request.setAttribute("namHoc", namHoc);
        request.getRequestDispatcher("thongke.jsp").forward(request, response);
    }
}