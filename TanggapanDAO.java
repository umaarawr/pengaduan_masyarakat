package pengaduan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * TanggapanDAO
 * - Menyimpan & mengambil tanggapan
 */
public class TanggapanDAO {

    public boolean save(Tanggapan t) throws SQLException {
        String sql = "INSERT INTO tanggapan (pengaduan_id, admin_id, isi) VALUES (?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, t.getPengaduanId());
            ps.setInt(2, t.getAdminId());
            ps.setString(3, t.getIsi());
            return ps.executeUpdate() > 0;
        }
    }

    public List<Tanggapan> findByPengaduanId(int pid) throws SQLException {
        String sql = "SELECT * FROM tanggapan WHERE pengaduan_id = ? ORDER BY tanggal DESC";
        List<Tanggapan> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, pid);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Tanggapan t = new Tanggapan();
                    t.setId(rs.getInt("id"));
                    t.setPengaduanId(rs.getInt("pengaduan_id"));
                    t.setAdminId(rs.getInt("admin_id"));
                    t.setIsi(rs.getString("isi"));
                    t.setTanggal(rs.getString("tanggal"));
                    list.add(t);
                }
            }
        }
        return list;
    }
}
