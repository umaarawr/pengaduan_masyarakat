package pengaduan;

import javax.swing.*;
import java.awt.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * LoginForm modern (Mint Green Minimalist)
 * - Auto-register jika NIK belum ada (sesuai permintaan).
 * - Komentar OOP: form ini membuat objek Masyarakat / Admin dan melemparkannya ke Dashboard.
 */
public class LoginForm extends JFrame {

    private JTextField txtNik;
    private JButton btnLogin;

    public LoginForm() {
        setTitle("Sistem Pengaduan - Login");
        setSize(420, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Background mint
        JPanel bg = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(228, 253, 245)); // very light mint
                g.fillRect(0,0,getWidth(),getHeight());
            }
        };
        bg.setLayout(new GridBagLayout());
        add(bg, BorderLayout.CENTER);

        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(340, 180));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 245, 230)),
                BorderFactory.createEmptyBorder(16,16,16,16)
        ));
        card.setLayout(new GridLayout(3,1,8,8));

        JLabel title = new JLabel("Masuk dengan NIK", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(new Color(6, 82, 64)); // dark mint

        txtNik = new JTextField();
        txtNik.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtNik.setBorder(BorderFactory.createLineBorder(new Color(210, 240, 225)));

        btnLogin = new JButton("Masuk");
        btnLogin.setBackground(new Color(0,153,102));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);

        card.add(title);
        card.add(txtNik);
        card.add(btnLogin);

        bg.add(card);

        // Event: saat login tekan Enter juga
        btnLogin.addActionListener(e -> attemptLogin());
        txtNik.addActionListener(e -> attemptLogin());
    }

    // Handle login + auto-register
    private void attemptLogin() {
        String nik = txtNik.getText().trim();
        if (nik.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan NIK terlebih dahulu.");
            return;
        }

        try {
            // cek admin
            AdminDAO ada = new AdminDAO();
            int adminId = ada.findAdminIdByNik(nik);
            if (adminId > 0) {
                Admin a = ada.findByNik(nik);
                new AdminDashboard(adminId).setVisible(true);
                dispose();
                return;
            }

            // cek masyarakat
            MasyarakatDAO mdao = new MasyarakatDAO();
            Masyarakat m = mdao.findByNik(nik);
            if (m == null) {
                // auto register (sederhana)
                String sql = "INSERT INTO masyarakat (nik,nama,alamat,no_telp) VALUES (?, 'Pengguna Baru', '-', '-')";

                try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
                    ps.setString(1, nik);
                    ps.executeUpdate();
                }
                m = mdao.findByNik(nik);
                JOptionPane.showMessageDialog(this, "Akun baru otomatis dibuat untuk NIK ini.");
            }

            new MasyarakatDashboard(m).setVisible(true);
            dispose();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Kesalahan koneksi: " + ex.getMessage());
        }
    }
}
