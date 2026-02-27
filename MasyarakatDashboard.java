package pengaduan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

/**
 * Dashboard untuk user (Masyarakat)
 * - Menunjukkan contoh relasi: objek Masyarakat dikirim ke Dashboard melalui constructor.
 * - Memungkinkan pembuatan, edit, hapus pengaduan.
 */
public class MasyarakatDashboard extends JFrame {

    private Masyarakat user;

    public MasyarakatDashboard(Masyarakat user) {
        this.user = user; // relasi antar objek: dashboard memiliki referensi ke objek user
        initComponents();
    }

    private void initComponents() {
        setTitle("Dashboard - " + user.getNama());
        setSize(700, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(12,12));
        main.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        main.setBackground(new Color(238, 251, 246));

        // Header
        JLabel lbl = new JLabel("Halo, " + user.getNama());
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lbl.setForeground(new Color(6,82,64));
        main.add(lbl, BorderLayout.NORTH);

        // Center buttons
        JPanel center = new JPanel(new GridLayout(1,2,12,12));
        center.setOpaque(false);

        JButton btnBuat = new JButton("Buat Pengaduan");
        btnBuat.setBackground(new Color(0,153,102));
        btnBuat.setForeground(Color.WHITE);

        JButton btnKelola = new JButton("Kelola Pengaduan Saya");
        btnKelola.setBackground(new Color(0,120,85));
        btnKelola.setForeground(Color.WHITE);

        center.add(btnBuat);
        center.add(btnKelola);

        main.add(center, BorderLayout.CENTER);

        // Footer logout
        JButton btnLogout = new JButton("Logout");
        btnLogout.setBackground(Color.WHITE);
        main.add(btnLogout, BorderLayout.SOUTH);

        setContentPane(main);

        // Events
        btnBuat.addActionListener(e -> new BuatPengaduanForm(user).setVisible(true));
        btnKelola.addActionListener(e -> showManageDialog());
        btnLogout.addActionListener(e -> {
            new LoginForm().setVisible(true);
            dispose();
        });
    }

    // Menampilkan dialog kelola (lihat, edit, hapus)
    private void showManageDialog() {
        try {
            PengaduanDAO pdao = new PengaduanDAO();
            List<Pengaduan> list = pdao.findByNik(user.getNik());
            String[] cols = {"ID","Judul","Isi (ringkas)","Status","Tanggal"};
            DefaultTableModel tm = new DefaultTableModel(cols, 0) {
                public boolean isCellEditable(int r, int c) { return false; }
            };
            for (Pengaduan p : list) {
                String ringkas = p.getIsi();
                if (ringkas.length() > 70) ringkas = ringkas.substring(0,70) + "...";
                tm.addRow(new Object[]{p.getId(), p.getJudul(), ringkas, p.getStatus(), p.getTanggal()});
            }

            JTable table = new JTable(tm);
            JScrollPane sp = new JScrollPane(table);

            String[] options = {"Tutup","Lihat Detail","Edit","Hapus"};
            int sel = JOptionPane.showOptionDialog(this, sp, "Pengaduan Saya",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

            if (sel == 1) {
                int r = table.getSelectedRow();
                if (r >= 0) {
                    int id = (int) tm.getValueAt(r, 0);
                    showDetail(id);
                }
            } else if (sel == 2) {
                int r = table.getSelectedRow();
                if (r >= 0) {
                    int id = (int) tm.getValueAt(r, 0);
                    Pengaduan p = pdao.findById(id);
                    if (p != null) {
                        EditPengaduanDialog edit = new EditPengaduanDialog(this, p);
                        edit.setVisible(true);
                    }
                }
            } else if (sel == 3) {
                int r = table.getSelectedRow();
                if (r >= 0) {
                    int id = (int) tm.getValueAt(r, 0);
                    if (JOptionPane.showConfirmDialog(this, "Hapus pengaduan id "+id+"?","Konfirmasi",JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                        if (pdao.delete(id)) JOptionPane.showMessageDialog(this, "Dihapus");
                        else JOptionPane.showMessageDialog(this, "Gagal menghapus");
                    }
                }
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }

    private void showDetail(int id) throws SQLException {
        PengaduanDAO pdao = new PengaduanDAO();
        Pengaduan p = pdao.findById(id);
        if (p == null) { JOptionPane.showMessageDialog(this, "Tidak ditemukan"); return; }

        TanggapanDAO tdao = new TanggapanDAO();
        java.util.List<Tanggapan> listT = tdao.findByPengaduanId(id);

        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(p.getId()).append("\n");
        sb.append("Judul: ").append(p.getJudul()).append("\n");
        sb.append("Isi: ").append(p.getIsi()).append("\n");
        sb.append("Status: ").append(p.getStatus()).append("\n\n");
        sb.append("Tanggapan:\n");
        if (listT.isEmpty()) sb.append("Belum ada tanggapan.\n");
        else for (Tanggapan t : listT) sb.append("- ").append(t.getIsi()).append("\n");

        JOptionPane.showMessageDialog(this, sb.toString(), "Detail Pengaduan", JOptionPane.INFORMATION_MESSAGE);
    }
}
