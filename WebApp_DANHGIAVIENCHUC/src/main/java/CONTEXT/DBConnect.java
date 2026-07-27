package CONTEXT;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {
    // Thông tin kết nối XAMPP mặc định
    private final String serverName = "localhost";
    private final String dbName = "danhgiavienchuc";
    private final String portNumber = "3306";
    private final String userID = "root";
    private final String password = ""; // Nếu XAMPP cài mật khẩu thì điền vào đây

    public Connection getConnection() throws Exception {
        // Đường dẫn kết nối có hỗ trợ tiếng Việt UTF-8
        String url = "jdbc:mysql://" + serverName + ":" + portNumber + "/" + dbName + "?useUnicode=true&characterEncoding=UTF-8";
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, userID, password);
    }

    // Viết thêm hàm main này để test thử kết nối ngay lập tức mà không cần bật Tomcat
    public static void main(String[] args) {
        try {
            DBConnect db = new DBConnect();
            if (db.getConnection() != null) {
                System.out.println("Tuyệt vời! Đã kết nối MySQL thành công!");
            }
        } catch (Exception e) {
            System.out.println("Kết nối thất bại. Lỗi: " + e.getMessage());
        }
    }
}