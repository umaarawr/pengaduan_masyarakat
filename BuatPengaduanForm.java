package pengaduan;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

/**
 * Form pembuatan pengaduan (modern)
 * - Validasi input
 * - Memanggil PengaduanDAO.insert
 */
public class BuatPengaduanForm extends JFrame {

    private Masyarakat user;
    private JTextField tfJudul;
    private JTextArea taIsi;

    public BuatPengaduanForm(Masyarakat user) {
        this.user = user;
        initComponents();
    }

    private void initComponents() {
        setTitle("Buat Pengaduan");
        setSize(480,360);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10,10));

        JPanel main = new JPanel(new BorderLayout(8,8));
        main.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        main.setBackground(new Color(238,251,246));

        JLabel top = new JLabel("Buat Pengaduan");
        top.setFont(new Font("Segoe UI", Font.BOLD, 18));
        top.setForeground(new Color(6,82,64));

        tfJudul = new JTextField();
        taIsi = new JTextArea(10, 40);
        taIsi.setLineWrap(true);
        taIsi.setWrapStyleWord(true);

        JButton btnKirim = new JButton("Kirim");
        btnKirim.setBackground(new Color(0,153,102));
        btnKirim.setForeground(Color.WHITE);

        JButton btnBatal = new JButton("Batal");

        main.add(top, BorderLayout.NORTH);
        JPanel center = new JPanel(new BorderLayout(6,6));
        center.add(new JLabel("Judul"), BorderLayout.NORTH);
        center.add(tfJudul, BorderLayout.CENTER);
        center.add(new JLabel("Isi Pengaduan"), BorderLayout.SOUTH);

        main.add(center, BorderLayout.CENTER);
        main.add(new JScrollPane(taIsi), BorderLayout.SOUTH);

        JPanel bottom = new JPanel();
        bottom.add(btnKirim);
        bottom.add(btnBatal);

        add(main, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        btnKirim.addActionListener(e -> kirim());
        btnBatal.addActionListener(e -> dispose());
    }

    private void kirim() {
        String judul = tfJudul.getText().trim();
        String isi = taIsi.getText().trim();
        if (judul.isEmpty() || isi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Judul dan isi harus diisi.");
            return;
        }

        try {
            Pengaduan p = new Pengaduan();
            p.setNik(user.getNik());
            p.setJudul(judul);
            p.setIsi(isi);
            p.setStatus("Menunggu");
            p.setFoto(null);

            PengaduanDAO dao = new PengaduanDAO();
            if (dao.insert(p)) {
                JOptionPane.showMessageDialog(this, "Terkirim.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal simpan.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }
}
