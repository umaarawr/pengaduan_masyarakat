package pengaduan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * AdminDAO: mencari admin berdasarkan nik.
 * - Perubahan: login admin cukup NIK (sesuai permintaan).
 */
public class AdminDAO {

    public int findAdminIdByNik(String nik) throws SQLException {
        String sql = "SELECT id, nama FROM admin WHERE nik = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nik);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }
        return -1;
    }

    public Admin findByNik(String nik) throws SQLException {
        String sql = "SELECT * FROM admin WHERE nik = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nik);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Admin a = new Admin();
                    a.setId(rs.getInt("id"));
                    a.setNik(rs.getString("nik"));
                    a.setNama(rs.getString("nama"));
                    return a;
                }
            }
        }
        return null;
    }
}
