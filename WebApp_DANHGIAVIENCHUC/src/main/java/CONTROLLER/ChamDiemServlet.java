package CONTROLLER;

import MODEL.ChamDiemDAO;
import MODEL.PhieuDanhGia;
import MODEL.VienChuc;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "ChamDiemServlet", value = "/ChamDiemServlet")
public class ChamDiemServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        VienChuc vc = (VienChuc) request.getSession().getAttribute("acc");
        if(vc == null) { response.sendRedirect("login.jsp"); return; }

        PhieuDanhGia phieu = new ChamDiemDAO().getPhieuDanhGia(vc.getMsvc());
        request.setAttribute("phieu", phieu);
        request.getRequestDispatcher("chamdiem.jsp").forward(request, response);
    }
}