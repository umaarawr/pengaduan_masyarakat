package pengaduan;

/**
 * Model Tanggapan
 * - digunakan oleh Admin untuk memberikan balasan
 */
public class Tanggapan {
    private int id;
    private int pengaduanId;
    private int adminId;
    private String isi;
    private String tanggal;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getPengaduanId() { return pengaduanId; }
    public void setPengaduanId(int pengaduanId) { this.pengaduanId = pengaduanId; }

    public int getAdminId() { return adminId; }
    public void setAdminId(int adminId) { this.adminId = adminId; }

    public String getIsi() { return isi; }
    public void setIsi(String isi) { this.isi = isi; }

    public String getTanggal() { return tanggal; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }
}
