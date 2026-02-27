package pengaduan;

/**
 * Model kelas Masyarakat
 * - Enkapsulasi: semua atribut private, akses via getter/setter.
 * - Represents an entity row di tabel masyarakat.
 */
public class Masyarakat {
    private String nik;
    private String nama;
    private String alamat;
    private String no_telp;

    public Masyarakat() {}

    // Konstruktor: memudahkan pembuatan objek (konsep konstruktor)
    public Masyarakat(String nik, String nama, String alamat, String no_telp) {
        this.nik = nik;
        this.nama = nama;
        this.alamat = alamat;
        this.no_telp = no_telp;
    }

    // Getter / Setter -> enkapsulasi
    public String getNik() { return nik; }
    public void setNik(String nik) { this.nik = nik; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    public String getNo_telp() { return no_telp; }
    public void setNo_telp(String no_telp) { this.no_telp = no_telp; }
}
