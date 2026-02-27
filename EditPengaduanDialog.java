package pengaduan;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

/**
 * Dialog modal untuk edit pengaduan
 * - Menempelkan pola OOP: menerima objek Pengaduan lalu mengubahnya lewat DAO.
 */
public class EditPengaduanDialog extends JDialog {

    private Pengaduan pengaduan;
    private JTextField tfJudul;
    private JTextArea taIsi;

    public EditPengaduanDialog(JFrame parent, Pengaduan p) {
        super(parent, "Edit Pengaduan", true);
        this.pengaduan = p;
        initComponents();
        tfJudul.setText(p.getJudul());
        taIsi.setText(p.getIsi());
        setSize(480,360);
        setLocationRelativeTo(parent);
    }

    private void initComponents() {
        setLayout(new BorderLayout(8,8));
        JPanel main = new JPanel(new BorderLayout(6,6));
        tfJudul = new JTextField();
        taIsi = new JTextArea(8,40);
        taIsi.setLineWrap(true);
        taIsi.setWrapStyleWord(true);

        JButton btnSave = new JButton("Simpan");
        JButton btnCancel = new JButton("Batal");

        btnSave.addActionListener(e -> save());
        btnCancel.addActionListener(e -> dispose());

        main.add(new JLabel("Judul"), BorderLayout.NORTH);
        main.add(tfJudul, BorderLayout.CENTER);
        main.add(new JLabel("Isi"), BorderLayout.SOUTH);

        add(main, BorderLayout.NORTH);
        add(new JScrollPane(taIsi), BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.add(btnSave);
        bottom.add(btnCancel);
        add(bottom, BorderLayout.SOUTH);
    }

    private void save() {
        String judul = tfJudul.getText().trim();
        String isi = taIsi.getText().trim();
        if (judul.isEmpty() || isi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Judul / isi tidak boleh kosong.");
            return;
        }
        pengaduan.setJudul(judul);
        pengaduan.setIsi(isi);
        try {
            PengaduanDAO pdao = new PengaduanDAO();
            if (pdao.update(pengaduan)) {
                JOptionPane.showMessageDialog(this, "Berhasil diperbarui.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal update.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }
}
