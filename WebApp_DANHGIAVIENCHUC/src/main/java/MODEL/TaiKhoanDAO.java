package MODEL;

import CONTEXT.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TaiKhoanDAO {
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    // Hàm tự động sinh mã viên chức mới (dạng VC001, VC002...)
    public String getMaVienChucMoi() {
        String query = "SELECT msvc FROM vienchuc ORDER BY msvc DESC LIMIT 1";
        try {
            conn = new DBConnect().getConnection();
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();
            if (rs.next()) {
                String lastId = rs.getString("msvc");
                if (lastId != null && lastId.startsWith("VC")) {
                    int num = Integer.parseInt(lastId.substring(2)) + 1;
                    return String.format("VC%03d", num);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "VC001"; // Trả về VC001 nếu database chưa có ai
    }

    // Hàm lưu vào Database với đủ các trường dữ liệu
    public boolean dangKyVienChuc(String msvc, String hoTen, String tenDangNhap, String matKhau, String msDonVi, String msChucVu) {
        // Gán mặc định quyen = 3 (Quyền giảng viên/nhân viên cơ bản)
        String query = "INSERT INTO vienchuc (msvc, hoten, ten, matkhau, msdonvi, mschucvu, quyen) VALUES (?, ?, ?, ?, ?, ?, 3)";
        try {
            if(conn == null || conn.isClosed()) conn = new DBConnect().getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, msvc);
            ps.setString(2, hoTen);
            ps.setString(3, tenDangNhap);
            ps.setString(4, matKhau);
            ps.setString(5, msDonVi);
            ps.setString(6, msChucVu);

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}