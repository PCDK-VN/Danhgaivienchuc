package MODEL;

import CONTEXT.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ChamDiemDAO {
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    // 1. LƯU HOẶC CẬP NHẬT ĐIỂM
    public boolean luuDiemDanhGia(String msvc, float a1, float a2, float a3, float a4, float b1, float b2_1, float b2_2, float b2_3, float b2_4, float c, float tongDiem, String xepLoai) {
        // Nếu msvc đã có trong bảng, nó sẽ tự động UPDATE. Nếu chưa có, nó sẽ INSERT
        String query = "INSERT INTO phieudanhgia (msvc, diem_a1, diem_a2, diem_a3, diem_a4, diem_b1, diem_b2_1, diem_b2_2, diem_b2_3, diem_b2_4, diem_c, tongdiem, xeploai) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE diem_a1=VALUES(diem_a1), diem_a2=VALUES(diem_a2), diem_a3=VALUES(diem_a3), diem_a4=VALUES(diem_a4), " +
                "diem_b1=VALUES(diem_b1), diem_b2_1=VALUES(diem_b2_1), diem_b2_2=VALUES(diem_b2_2), diem_b2_3=VALUES(diem_b2_3), diem_b2_4=VALUES(diem_b2_4), diem_c=VALUES(diem_c), tongdiem=VALUES(tongdiem), xeploai=VALUES(xeploai)";
        try {
            conn = new DBConnect().getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, msvc); ps.setFloat(2, a1); ps.setFloat(3, a2); ps.setFloat(4, a3); ps.setFloat(5, a4);
            ps.setFloat(6, b1); ps.setFloat(7, b2_1); ps.setFloat(8, b2_2); ps.setFloat(9, b2_3); ps.setFloat(10, b2_4);
            ps.setFloat(11, c); ps.setFloat(12, tongDiem); ps.setString(13, xepLoai);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    // 2. GỌI ĐIỂM CŨ LÊN (CHO TRANG CHẤM ĐIỂM VÀ ĐÁNH GIÁ)
    public PhieuDanhGia getPhieuDanhGia(String msvc) {
        String query = "SELECT * FROM phieudanhgia WHERE msvc = ?";
        try {
            conn = new DBConnect().getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, msvc);
            rs = ps.executeQuery();
            if (rs.next()) {
                return new PhieuDanhGia(rs.getString("msvc"), rs.getFloat("diem_a1"), rs.getFloat("diem_a2"), rs.getFloat("diem_a3"), rs.getFloat("diem_a4"),
                        rs.getFloat("diem_b1"), rs.getFloat("diem_b2_1"), rs.getFloat("diem_b2_2"), rs.getFloat("diem_b2_3"), rs.getFloat("diem_b2_4"),
                        rs.getFloat("diem_c"), rs.getFloat("tongdiem"), rs.getString("xeploai"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }
}