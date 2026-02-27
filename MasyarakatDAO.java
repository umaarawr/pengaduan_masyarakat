package pengaduan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * MasyarakatDAO
 * - Single Responsibility: bertugas akses tabel masyarakat
 * - Menunjukkan relasi objek: menghasilkan objek Masyarakat dari ResultSet
 */
public class MasyarakatDAO {

    public Masyarakat findByNik(String nik) throws SQLException {
        String sql = "SELECT * FROM masyarakat WHERE nik = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nik);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Masyarakat(
                        rs.getString("nik"),
                        rs.getString("nama"),
                        rs.getString("alamat"),
                        rs.getString("no_telp")
                    );
                }
            }
        }
        return null;
    }

    public boolean save(Masyarakat m) throws SQLException {
        String sql = "INSERT INTO masyarakat (nik,nama,alamat,no_telp) VALUES (?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, m.getNik());
            ps.setString(2, m.getNama());
            ps.setString(3, m.getAlamat());
            ps.setString(4, m.getNo_telp());
            return ps.executeUpdate() > 0;
        }
    }
}
