package pengaduan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * AdminDashboard:
 * - Memperlihatkan pengaduan, mengubah status, memberi tanggapan.
 * - Menampilkan juga daftar NIK masyarakat yang pernah mengadu (di console & popup).
 */
public class AdminDashboard extends JFrame {

    private int adminId;

    public AdminDashboard(int adminId) {
        this.adminId = adminId;
        initComponents();
        loadData();
    }

    private JTable table;
    private PengaduanDAO pdao = new PengaduanDAO();

    private void initComponents() {
        setTitle("Admin Dashboard");
        setSize(1000, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(8,8));
        root.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        root.setBackground(new Color(238,251,246));

        // Top bar
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnRefresh = new JButton("Refresh");
        JButton btnLogout = new JButton("Logout");
        top.add(btnRefresh);
        top.add(btnLogout);

        root.add(top, BorderLayout.NORTH);

        table = new JTable();
        root.add(new JScrollPane(table), BorderLayout.CENTER);

        btnRefresh.addActionListener(e -> loadData());
        btnLogout.addActionListener(e -> {
            new LoginForm().setVisible(true);
            dispose();
        });

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    int r = table.getSelectedRow();
                    if (r >= 0) {
                        int id = (int) table.getValueAt(r, 0);
                        showActionDialog(id);
                    }
                }
            }
        });

        setContentPane(root);
    }

    private void loadData() {
        try {
            List<Pengaduan> list = pdao.findAll();
            String[] cols = {"ID","NIK","Judul","Isi (ringkas)","Status","Tanggal"};
            DefaultTableModel tm = new DefaultTableModel(cols,0) {
                public boolean isCellEditable(int r, int c){ return false; }
            };
            Set<String> nikSet = new HashSet<>();
            for (Pengaduan p : list) {
                String ringkas = p.getIsi();
                if (ringkas.length() > 80) ringkas = ringkas.substring(0,80) + "...";
                tm.addRow(new Object[]{p.getId(), p.getNik(), p.getJudul(), ringkas, p.getStatus(), p.getTanggal()});
                nikSet.add(p.getNik());
            }
            table.setModel(tm);

            // Tampilkan ringkasan masyarakat yang pernah mengadu (console)
            StringBuilder info = new StringBuilder("Masyarakat yang pernah mengadu:\n");
            for (String n : nikSet) info.append("- ").append(n).append("\n");
            System.out.println(info.toString());

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error load data: "+ex.getMessage());
        }
    }

    private void showActionDialog(int id) {
        String[] options = {"Ubah Status","Beri Tanggapan","Lihat Detail"};
        int sel = JOptionPane.showOptionDialog(this, "Pilih aksi", "Aksi", JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
        try {
            if (sel == 0) {
                String[] status = {"Menunggu","Diproses","Selesai"};
                String s = (String) JOptionPane.showInputDialog(this, "Pilih status", "Status", JOptionPane.QUESTION_MESSAGE, null, status, status[0]);
                if (s != null && pdao.updateStatus(id, s)) {
                    JOptionPane.showMessageDialog(this, "Status diperbarui.");
                    loadData();
                }
            } else if (sel == 1) {
                String isi = JOptionPane.showInputDialog(this, "Tulis tanggapan:");
                if (isi != null && !isi.trim().isEmpty()) {
                    Tanggapan t = new Tanggapan();
                    t.setPengaduanId(id);
                    t.setAdminId(adminId);
                    t.setIsi(isi.trim());
                    TanggapanDAO tdao = new TanggapanDAO();
                    if (tdao.save(t)) JOptionPane.showMessageDialog(this, "Tanggapan tersimpan.");
                }
            } else if (sel == 2) {
                Pengaduan p = pdao.findById(id);
                StringBuilder sb = new StringBuilder();
                sb.append("ID: ").append(p.getId()).append("\n");
                sb.append("NIK: ").append(p.getNik()).append("\n");
                sb.append("Judul: ").append(p.getJudul()).append("\n");
                sb.append("Isi: ").append(p.getIsi()).append("\n");
                sb.append("Status: ").append(p.getStatus()).append("\n");
                JOptionPane.showMessageDialog(this, sb.toString(), "Detail", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }
}
