package vn.iotstar.configs;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBContext {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/testdb"; // đổi testdb thành tên DB của bạn
    private static final String USER_NAME = "root";  // user MySQL
    private static final String PASSWORD = "";       // password MySQL

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Nạp driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Kết nối
            conn = DriverManager.getConnection(DB_URL, USER_NAME, PASSWORD);
            System.out.println("✅ Kết nối MySQL thành công!");
        } catch (Exception e) {
            System.out.println("❌ Kết nối MySQL thất bại!");
            e.printStackTrace();
        }
        return conn;
    }

    // ✅ Hàm main để test kết nối
    public static void main(String[] args) {
        Connection conn = getConnection();
        if (conn != null) {
            try {
                conn.close();
                System.out.println("🔒 Đóng kết nối thành công!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
