package MODEL;

import CONTEXT.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class VienChucDAO {
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    // 1. HÀM KIỂM TRA ĐĂNG NHẬP
    public VienChuc checkLogin(String username, String password) {
        String query = "SELECT * FROM vienchuc WHERE ten = ? AND matkhau = ?";
        try {
            conn = new DBConnect().getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, password);
            rs = ps.executeQuery();

            if (rs.next()) {
                // Giữ nguyên hàm tạo 5 tham số của bạn
                VienChuc vc = new VienChuc(
                        rs.getString("msvc"),
                        rs.getString("hoten"),
                        rs.getString("ten"),
                        rs.getString("matkhau"),
                        rs.getString("quyen")
                );

                // BỔ SUNG QUAN TRỌNG NHẤT: Set thêm chức vụ vào đối tượng vc
                vc.setMschucvu(rs.getString("mschucvu"));

                // (Tùy chọn) Bạn có thể set thêm msdonvi nếu sau này hệ thống cần phân quyền theo Khoa/Phòng
                // vc.setMsdonvi(rs.getString("msdonvi"));

                return vc;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // 2. HÀM ĐĂNG KÝ TÀI KHOẢN MỚI
    public boolean dangKy(String msvc, String hoten, String ten, String matkhau, String msdonvi, String mschucvu) {
        // Mặc định người mới đăng ký sẽ có quyền là '3' (nhân viên bình thường)
        String query = "INSERT INTO vienchuc (msvc, hoten, ten, matkhau, msdonvi, mschucvu, quyen) VALUES (?, ?, ?, ?, ?, ?, '3')";
        try {
            conn = new DBConnect().getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, msvc);
            ps.setString(2, hoten);
            ps.setString(3, ten);
            ps.setString(4, matkhau);
            ps.setString(5, msdonvi);
            ps.setString(6, mschucvu);

            // executeUpdate trả về số dòng bị ảnh hưởng. Nếu > 0 nghĩa là chèn thành công
            int row = ps.executeUpdate();
            return row > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}