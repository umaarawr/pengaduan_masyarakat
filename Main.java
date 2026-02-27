package pengaduan;

import javax.swing.SwingUtilities;

/**
 * Entry point aplikasi.
 * Menjalankan GUI pada Event Dispatch Thread (EDT) — best practice Swing.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                if (DBConnection.getConnection() != null) {
                    System.out.println("Koneksi database berhasil!");
                }
            } catch (Exception e) {
                System.err.println("Koneksi DB error: " + e.getMessage());
            }
            new LoginForm().setVisible(true);
        });
    }
}
