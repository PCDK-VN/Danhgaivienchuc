package CONTROLLER;

import MODEL.KeHoachDAO;
import MODEL.VienChuc;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "TaoKeHoachServlet", value = "/TaoKeHoachServlet")
public class TaoKeHoachServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        VienChuc vc = (VienChuc) request.getSession().getAttribute("acc");
        if(vc == null) { response.sendRedirect("login.jsp"); return; }

        String namhoc = request.getParameter("namhoc");

        // Gọi hàm tạo kế hoạch mới trong DAO
        KeHoachDAO dao = new KeHoachDAO();
        boolean success = dao.taoKeHoachMoi(vc.getMsvc(), namhoc);

        // Sau khi tạo xong bảng mskhvc, load lại chính trang Kế hoạch của học kỳ đó
        response.sendRedirect("KeHoachServlet?namhoc=" + namhoc);
    }
}