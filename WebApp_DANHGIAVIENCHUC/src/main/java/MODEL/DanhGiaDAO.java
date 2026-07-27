package MODEL;

import CONTEXT.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DanhGiaDAO {
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    public List<TongHopDanhGia> layBaoCaoTongHop(String namHoc) {
        List<TongHopDanhGia> list = new ArrayList<>();
        // Truy vấn nối các bảng: vienchuc, donvi, chucvu, phieudanhgia
        String query = "SELECT v.hoten, d.tendonvi, c.tenchucvu, " +
                "IFNULL(p.tongdiem, 0) AS chamdiem, " +
                "IFNULL(p.xeploai, 'Chưa đánh giá') AS xeploai " +
                "FROM vienchuc v " +
                "LEFT JOIN donvi d ON v.msdonvi = d.msdonvi " +
                "LEFT JOIN chucvu c ON v.mschucvu = c.mschucvu " +
                "LEFT JOIN phieudanhgia p ON v.msvc = p.msvc AND p.namhoc = ?";
        try {
            conn = new DBConnect().getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, namHoc);
            rs = ps.executeQuery();

            while (rs.next()) {
                // Tạm thời set số liệu Giảng dạy và NCKH thành chuỗi rỗng hoặc giả định,
                // sau này bạn có thể viết sub-query để cộng (SUM) dữ liệu từ bảng chitietkhthvcgv
                list.add(new TongHopDanhGia(
                        rs.getString("hoten"),
                        rs.getString("tendonvi"),
                        rs.getString("tenchucvu"),
                        "Theo bảng chi tiết", // KH Giảng dạy
                        "Theo bảng chi tiết", // TH Giảng dạy
                        "Theo bảng chi tiết", // KH NCKH
                        "Theo bảng chi tiết", // TH NCKH
                        rs.getFloat("chamdiem"),
                        rs.getString("xeploai")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
    public List<ThongKeDonVi> getThongKeTheoDonVi(String namHoc) {
        List<ThongKeDonVi> list = new ArrayList<>();
        // Kết nối bảng donvi, vienchuc và phieudanhgia để gom nhóm theo tên đơn vị
        String query = "SELECT d.tendonvi, " +
                "SUM(CASE WHEN p.xeploai LIKE '%xuất sắc%' THEN 1 ELSE 0 END) AS htxs, " +
                "SUM(CASE WHEN p.xeploai LIKE '%tốt%' THEN 1 ELSE 0 END) AS htt, " +
                "SUM(CASE WHEN p.xeploai = 'Hoàn thành' OR p.xeploai = 'Hoàn thành nhiệm vụ' THEN 1 ELSE 0 END) AS ht, " +
                "SUM(CASE WHEN p.xeploai LIKE '%Không hoàn thành%' THEN 1 ELSE 0 END) AS kht " +
                "FROM donvi d " +
                "LEFT JOIN vienchuc v ON d.msdonvi = v.msdonvi " +
                "LEFT JOIN phieudanhgia p ON v.msvc = p.msvc AND p.namhoc = ? " +
                "GROUP BY d.tendonvi";
        try {
            if(conn == null || conn.isClosed()) conn = new DBConnect().getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, namHoc);
            rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new ThongKeDonVi(
                        rs.getString("tendonvi"),
                        rs.getInt("htxs"),
                        rs.getInt("htt"),
                        rs.getInt("ht"),
                        rs.getInt("kht"),
                        "" // Cột ghi chú để trống
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}