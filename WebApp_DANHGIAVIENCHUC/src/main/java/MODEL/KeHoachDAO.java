package MODEL;

import CONTEXT.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class KeHoachDAO {
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    // 1. Lấy danh sách công việc lọc theo cả MÃ VIÊN CHỨC và NĂM HỌC
    public List<ChiTietKeHoach> getDanhSachCongViec(String msvc, String namhoc) {
        List<ChiTietKeHoach> list = new ArrayList<>();
        String query = "SELECT c.* FROM chitietkhthvcgv c JOIN kehoachvc k ON c.mskhvc = k.mskhvc WHERE k.msvc = ? AND k.namhoc = ?";
        try {
            conn = new DBConnect().getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, msvc);
            ps.setString(2, namhoc); // Truyền năm học vào SQL
            rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new ChiTietKeHoach(
                        rs.getInt("id"), rs.getString("mskhvc"), rs.getString("muc"),
                        rs.getString("congviec"), rs.getString("kehoachthuchien"),
                        rs.getString("chitieu"), rs.getString("thoigiankh"),
                        rs.getString("sanphamkh"), rs.getString("ghichu"), rs.getString("kiemtra"),
                        boxRong(rs.getString("ketqua")), boxRong(rs.getString("minhchung"))
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 2. Hàm tự động sinh mã KH mới (VD: KH007 -> KH008)
    public String taoMaKhMoi() {
        String query = "SELECT mskhvc FROM kehoachvc ORDER BY mskhvc DESC LIMIT 1";
        try {
            conn = new DBConnect().getConnection();
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();
            if (rs.next()) {
                String maxMa = rs.getString("mskhvc"); // VD: "KH007"
                if (maxMa != null && maxMa.startsWith("KH")) {
                    int so = Integer.parseInt(maxMa.substring(2)) + 1; // Lấy 007 + 1 = 8
                    return String.format("KH%03d", so); // Đắp lại thành KH008
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "KH001"; // Nếu bảng trống thì bắt đầu từ KH001
    }

    // 3. Hàm khởi tạo kế hoạch mới HOÀN CHỈNH (Tạo bảng kehoachvc + Tạo khung chitietkhthvcgv)
    public boolean taoKeHoachMoi(String msvc, String namhoc) {
        String maKhMoi = taoMaKhMoi();
        String ngayHienTai = LocalDate.now().toString();

        String sqlMaster = "INSERT INTO kehoachvc (mskhvc, msvc, ngay, namhoc, danhhieu, khenthuong, xacnhan, duyet) VALUES (?, ?, ?, ?, '', '', '0', '0')";
        // Đã sửa kiemtra thành '0' thay vì '' để tránh lỗi ép kiểu DB
        String sqlDetail = "INSERT INTO chitietkhthvcgv (mskhvc, muc, congviec, kehoachthuchien, chitieu, thoigiankh, sanphamkh, ghichu, kiemtra, ketqua, minhchung) VALUES " +
                "(?, 'I', 'Công tác giảng dạy', '', '', '', '', '', '0', '', ''), " +
                "(?, 'II', 'Công tác nghiên cứu khoa học', '', '', '', '', '', '0', '', ''), " +
                "(?, 'III', 'Công tác khác', '', '', '', '', '', '0', '', '')";

        try {
            conn = new DBConnect().getConnection();

            // Bước 3.1: Tạo dòng Kế hoạch tổng
            ps = conn.prepareStatement(sqlMaster);
            ps.setString(1, maKhMoi);
            ps.setString(2, msvc);
            ps.setString(3, ngayHienTai);
            ps.setString(4, namhoc);
            int rowMaster = ps.executeUpdate();

            // Bước 3.2: Tạo ngay 3 dòng danh mục mặc định vào bảng chi tiết
            if (rowMaster > 0) {
                ps = conn.prepareStatement(sqlDetail);
                ps.setString(1, maKhMoi);
                ps.setString(2, maKhMoi);
                ps.setString(3, maKhMoi);
                return ps.executeUpdate() > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private String boxRong(String str) {
        return (str == null) ? "" : str;
    }

    // ========================================================================
    // CÁC HÀM ĐƯỢC BỔ SUNG ĐỂ HỖ TRỢ LƯU/CẬP NHẬT TRÊN GIAO DIỆN KEHOACH.JSP
    // ========================================================================

    // 4. Lấy Mã kế hoạch (mskhvc) dựa vào mã viên chức và năm học
    public String getMaKeHoach(String msvc, String namhoc) {
        String sql = "SELECT mskhvc FROM kehoachvc WHERE msvc = ? AND namhoc = ?";
        try {
            conn = new DBConnect().getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, msvc);
            ps.setString(2, namhoc);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("mskhvc");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // 5. Thêm mới công việc vào bảng chi tiết (Ít dùng nếu chỉ cập nhật 3 dòng cố định)
    public void insertCongViec(String mskhvc, String muc, String congviec, String kehoachthuchien,
                               String chitieu, String thoigiankh, String sanphamkh, String ghichu, String kiemtra) {
        String sql = "INSERT INTO chitietkhthvcgv (mskhvc, muc, congviec, kehoachthuchien, chitieu, thoigiankh, sanphamkh, ghichu, kiemtra, tuxacnhan, donvixacnhan) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, '0', '0')";
        try {
            conn = new DBConnect().getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, mskhvc);
            ps.setString(2, muc);
            ps.setString(3, congviec);
            ps.setString(4, kehoachthuchien);
            ps.setString(5, chitieu);
            ps.setString(6, thoigiankh);
            ps.setString(7, sanphamkh);
            ps.setString(8, ghichu);
            ps.setString(9, kiemtra);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 6. Cập nhật công việc cũ (Dùng chính cho nút "Lưu")
    public void updateCongViec(int id, String muc, String congviec, String kehoachthuchien,
                               String chitieu, String thoigiankh, String sanphamkh, String ghichu, String kiemtra) {
        String sql = "UPDATE chitietkhthvcgv SET muc=?, congviec=?, kehoachthuchien=?, chitieu=?, thoigiankh=?, sanphamkh=?, ghichu=?, kiemtra=? WHERE id=?";
        try {
            conn = new DBConnect().getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, muc);
            ps.setString(2, congviec);
            ps.setString(3, kehoachthuchien);
            ps.setString(4, chitieu);
            ps.setString(5, thoigiankh);
            ps.setString(6, sanphamkh);
            ps.setString(7, ghichu);
            ps.setString(8, kiemtra);
            ps.setInt(9, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}