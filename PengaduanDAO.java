package pengaduan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * PengaduanDAO: operasi CRUD untuk pengaduan
 * - mapRow membantu memetakan ResultSet ke objek Pengaduan (separation of concerns)
 */
public class PengaduanDAO {

    public boolean insert(Pengaduan p) throws SQLException {
        String sql = "INSERT INTO pengaduan (nik,judul,isi,foto,status) VALUES (?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNik());
            ps.setString(2, p.getJudul());
            ps.setString(3, p.getIsi());
            ps.setString(4, p.getFoto());
            ps.setString(5, p.getStatus() == null ? "Menunggu" : p.getStatus());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(Pengaduan p) throws SQLException {
        String sql = "UPDATE pengaduan SET judul = ?, isi = ?, foto = ? WHERE id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getJudul());
            ps.setString(2, p.getIsi());
            ps.setString(3, p.getFoto());
            ps.setInt(4, p.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM pengaduan WHERE id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Pengaduan> findByNik(String nik) throws SQLException {
        String sql = "SELECT * FROM pengaduan WHERE nik = ? ORDER BY tanggal DESC";
        List<Pengaduan> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nik);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    public Pengaduan findById(int id) throws SQLException {
        String sql = "SELECT * FROM pengaduan WHERE id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public List<Pengaduan> findAll() throws SQLException {
        String sql = "SELECT * FROM pengaduan ORDER BY tanggal DESC";
        List<Pengaduan> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public boolean updateStatus(int id, String status) throws SQLException {
        String sql = "UPDATE pengaduan SET status = ? WHERE id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Pengaduan mapRow(ResultSet rs) throws SQLException {
        Pengaduan p = new Pengaduan();
        p.setId(rs.getInt("id"));
        p.setNik(rs.getString("nik"));
        p.setJudul(rs.getString("judul"));
        p.setIsi(rs.getString("isi"));
        p.setFoto(rs.getString("foto"));
        p.setStatus(rs.getString("status"));
        p.setTanggal(rs.getString("tanggal"));
        return p;
    }
}
