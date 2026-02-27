package pengaduan;

import javax.swing.*;
import java.sql.SQLException;

public class AdminLoginForm extends JFrame {
    private JPanel mainPanel;
    private JTextField tfUser;
    private JPasswordField pfPass;
    private JButton btnLogin;
    private JButton btnBack;

    public AdminLoginForm() {
        setContentPane(mainPanel);
        setTitle("Login Admin");
        setSize(360,200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        btnLogin.addActionListener(e -> {
            String u = tfUser.getText().trim();
            String p = new String(pfPass.getPassword());
            if (u.isEmpty() || p.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Username/password harus diisi");
                return;
            }
            try {
                AdminDAO dao = new AdminDAO();
                int adminId = dao.login(u,p);
                if (adminId > 0) {
                    new AdminDashboard(adminId).setVisible(true);
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Login gagal");
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        btnBack.addActionListener(e -> {
            new LoginForm().setVisible(true);
            this.dispose();
        });
    }
}
