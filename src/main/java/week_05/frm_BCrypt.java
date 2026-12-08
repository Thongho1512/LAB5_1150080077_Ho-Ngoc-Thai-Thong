package week_05;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class frm_BCrypt extends JFrame {

    private JTextField txt_user;
    private JPasswordField txt_password;
    private JButton btn_hash;
    private JButton btn_verify;
    private JTextArea txt_hash;
    private JButton btn_register;
    private JButton btn_login;
    private JLabel lbl_result;
    private JLabel lbl_status;

    public frm_BCrypt() {
        UiHelper.initNimbus();
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("BCrypt Password");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 12));
        mainPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel lblTitle = new JLabel("BĂM MẬT KHẨU BẰNG BCRYPT", SwingConstants.LEFT);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setPreferredSize(new Dimension(620, 34));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 0, 5, 8);
        gbc.anchor = GridBagConstraints.WEST;

        // Row 0: Username
        gbc.gridx = 0; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        JLabel lblUser = new JLabel("Username:");
        lblUser.setPreferredSize(new Dimension(100, 22));
        formPanel.add(lblUser, gbc);

        gbc.gridx = 1;
        txt_user = new JTextField("sinhvien01");
        txt_user.setPreferredSize(new Dimension(250, 28));
        formPanel.add(txt_user, gbc);

        // Row 1: Password + hint
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel lblPass = new JLabel("Password:");
        lblPass.setPreferredSize(new Dimension(100, 22));
        formPanel.add(lblPass, gbc);

        gbc.gridx = 1;
        txt_password = new JPasswordField("");
        txt_password.setPreferredSize(new Dimension(250, 28));
        JLabel lblPwHint = new JLabel("(ít nhất 8 ký tự)");
        lblPwHint.setPreferredSize(new Dimension(250, 22));
        formPanel.add(UiHelper.hRow(10, txt_password, lblPwHint), gbc);

        // Row 2: Hash / Verify
        gbc.gridx = 1; gbc.gridy = 2;
        btn_hash = new JButton("Hash Password");
        btn_hash.setPreferredSize(new Dimension(140, 30));
        btn_hash.addActionListener(this::btn_hashActionPerformed);

        btn_verify = new JButton("Verify Password");
        btn_verify.setPreferredSize(new Dimension(150, 30));
        btn_verify.addActionListener(this::btn_verifyActionPerformed);

        formPanel.add(UiHelper.hRow(10, btn_hash, btn_verify), gbc);

        // Row 3: BCrypt hash
        gbc.gridx = 0; gbc.gridy = 3; gbc.anchor = GridBagConstraints.NORTHWEST;
        JLabel lblHash = new JLabel("BCrypt hash:");
        lblHash.setPreferredSize(new Dimension(100, 22));
        formPanel.add(lblHash, gbc);

        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        txt_hash = new JTextArea(2, 40);
        txt_hash.setLineWrap(true);
        JScrollPane spHash = new JScrollPane(txt_hash);
        spHash.setPreferredSize(new Dimension(520, 46));
        formPanel.add(spHash, gbc);

        // Row 4: Register SQL / Login SQL
        gbc.gridx = 1; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE;
        btn_register = new JButton("Register SQL");
        btn_register.setPreferredSize(new Dimension(140, 30));
        btn_register.addActionListener(this::btn_registerActionPerformed);

        btn_login = new JButton("Login SQL");
        btn_login.setPreferredSize(new Dimension(150, 30));
        btn_login.addActionListener(this::btn_loginActionPerformed);

        formPanel.add(UiHelper.hRow(10, btn_register, btn_login), gbc);

        // Row 5: Kết quả
        gbc.gridx = 0; gbc.gridy = 5; gbc.anchor = GridBagConstraints.WEST; gbc.weightx = 0;
        JLabel lblKetQua = new JLabel("Kết quả:");
        lblKetQua.setPreferredSize(new Dimension(100, 22));
        formPanel.add(lblKetQua, gbc);

        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        lbl_result = new JLabel("");
        lbl_result.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lbl_result.setPreferredSize(new Dimension(380, 38));
        formPanel.add(lbl_result, gbc);

        // Row 6: Status
        gbc.gridx = 1; gbc.gridy = 6;
        lbl_status = new JLabel("Nhập mật khẩu rồi bấm Hash Password.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        formPanel.add(lbl_status, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        setContentPane(mainPanel);
        pack();
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            long start = System.currentTimeMillis();
            String hash = BCryptUtil.hash(password);
            txt_hash.setText(hash);
            lbl_result.setText("");
            lbl_status.setText("Băm mất " + (System.currentTimeMillis() - start) + " ms. Bấm lại: chuỗi khác (salt mới).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Mật khẩu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = BCryptUtil.verify(password, txt_hash.getText().trim());
            lbl_result.setText(ok ? "ĐÚNG mật khẩu" : "SAI mật khẩu");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_registerActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            UserDao.register(txt_user.getText(), password);
            lbl_result.setText("");
            lbl_status.setText("Đăng ký thành công (SQL Server chỉ lưu chuỗi BCrypt).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_loginActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = UserDao.login(txt_user.getText(), password);
            lbl_result.setText(ok ? "ĐĂNG NHẬP THÀNH CÔNG" : "SAI USERNAME/MẬT KHẨU");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        UiHelper.initNimbus();
        java.awt.EventQueue.invokeLater(() -> new frm_BCrypt().setVisible(true));
    }
}
