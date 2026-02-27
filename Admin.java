package pengaduan;

/**
 * Admin model (relasi ke tabel admin)
 * - Menunjukkan relasi antar kelas: Admin terkait Masyarakat melalui nik (FK)
 */
public class Admin {
    private int id;
    private String nik;
    private String nama;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNik() { return nik; }
    public void setNik(String nik) { this.nik = nik; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
}
