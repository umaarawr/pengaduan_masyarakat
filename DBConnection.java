package pengaduan;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection
 * - Menyediakan koneksi database (singleton sederhana).
 * - Metode statik: praktis dipanggil tanpa membuat objek -> contoh penggunaan "metode statik".
 *
 * Konsep OOP: metode statik (bukan bagian dari objek), enkapsulasi konfigurasi koneksi.
 */
public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/db_pengaduan?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = ""; // sesuaikan

    // Field statik menyimpan satu instance connection (singleton sederhana)
    private static Connection conn;

    // synchronized untuk thread-safety jika GUI multi-threaded memanggil.
    public static synchronized Connection getConnection() throws SQLException {
        if (conn == null || conn.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
            } catch (ClassNotFoundException e) {
                throw new SQLException("MySQL JDBC Driver not found.", e);
            }
            conn = DriverManager.getConnection(URL, USER, PASS);
        }
        return conn;
    }
}
