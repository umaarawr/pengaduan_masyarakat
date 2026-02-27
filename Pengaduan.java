package pengaduan;

/**
 * Model Pengaduan
 * - Cocok dengan DAO dan tabel pengaduan
 * - Memakai enkapsulasi + getter/setter
 */
public class Pengaduan {
    private int id;
    private String nik;
    private String judul;
    private String isi;
    private String foto;
    private String tanggal;
    private String status;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNik() { return nik; }
    public void setNik(String nik) { this.nik = nik; }

    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public String getIsi() { return isi; }
    public void setIsi(String isi) { this.isi = isi; }

    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }

    public String getTanggal() { return tanggal; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
