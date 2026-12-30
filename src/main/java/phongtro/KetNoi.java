package phongtro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/** Kết nối SQL Server dùng cho đăng nhập, quản lý phòng và người thuê. */
public final class KetNoi {
    private KetNoi() {}

    public static Connection mo() throws SQLException {
        String url = System.getenv().getOrDefault("PHONGTRO_URL",
            "jdbc:sqlserver://127.0.0.1:14333;databaseName=QuanLyPhongTro_Nhom12_Demo;"
            + "encrypt=true;trustServerCertificate=true;loginTimeout=5;");
        Properties p = new Properties();
        String user = System.getenv("PHONGTRO_USER");
        if (user == null || user.isBlank()) {
            p.setProperty("integratedSecurity", "true");
        } else {
            p.setProperty("user", user);
            p.setProperty("password", System.getenv().getOrDefault("PHONGTRO_PASSWORD",""));
        }
        return DriverManager.getConnection(url,p);
    }
}
