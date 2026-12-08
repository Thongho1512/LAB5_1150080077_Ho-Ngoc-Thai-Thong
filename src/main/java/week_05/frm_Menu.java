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
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class frm_Menu extends JFrame {

    private JButton btn_md5;
    private JButton btn_sha;
    private JButton btn_file;
    private JButton btn_ssl;
    private JButton btn_bcrypt;
    private JButton btn_sql;
    private JButton btn_history;

    public frm_Menu() {
        UiHelper.initNimbus();
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("LAB 5 - Hàm băm");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 12));
        mainPanel.setBorder(new EmptyBorder(15, 20, 20, 20));

        JPanel headerPanel = new JPanel(new BorderLayout(0, 6));
        JLabel lblTitle = new JLabel("LAB 5 - HÀM BĂM, CHỨNG CHỈ SỐ, BCRYPT", SwingConstants.LEFT);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setPreferredSize(new Dimension(640, 38));

        JLabel lblSub = new JLabel("Chọn bài để mở form tương ứng:");
        lblSub.setPreferredSize(new Dimension(640, 22));

        headerPanel.add(lblTitle, BorderLayout.NORTH);
        headerPanel.add(lblSub, BorderLayout.SOUTH);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;

        btn_md5 = menuButton("5.1 MD5", this::btn_md5ActionPerformed);
        btn_sha = menuButton("5.2 SHA", this::btn_shaActionPerformed);
        btn_file = menuButton("5.3 File Hash", this::btn_fileActionPerformed);
        btn_ssl = menuButton("5.4 Chứng chỉ X.509", this::btn_sslActionPerformed);
        btn_bcrypt = menuButton("5.5 BCrypt", this::btn_bcryptActionPerformed);
        btn_sql = menuButton("Kết nối SQL Server", this::btn_sqlActionPerformed);
        btn_history = menuButton("Xem lịch sử băm", this::btn_historyActionPerformed);

        gbc.insets = new Insets(6, 0, 6, 20);
        gbc.gridx = 0; gbc.gridy = 0;
        gridPanel.add(btn_md5, gbc);
        gbc.gridx = 1;
        gridPanel.add(btn_sha, gbc);
        gbc.insets = new Insets(6, 0, 6, 0);
        gbc.gridx = 2;
        gridPanel.add(btn_file, gbc);

        gbc.insets = new Insets(6, 0, 6, 20);
        gbc.gridx = 0; gbc.gridy = 1;
        gridPanel.add(btn_ssl, gbc);
        gbc.gridx = 1;
        gridPanel.add(btn_bcrypt, gbc);
        gbc.insets = new Insets(6, 0, 6, 0);
        gbc.gridx = 2;
        gridPanel.add(btn_sql, gbc);

        gbc.insets = new Insets(6, 0, 6, 20);
        gbc.gridx = 0; gbc.gridy = 2;
        gridPanel.add(btn_history, gbc);

        mainPanel.add(gridPanel, BorderLayout.CENTER);
        setContentPane(mainPanel);
        pack();
    }

    private static JButton menuButton(String text, java.awt.event.ActionListener listener) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(200, 30));
        btn.addActionListener(listener);
        return btn;
    }

    private void btn_md5ActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_MD5().setVisible(true);
    }

    private void btn_shaActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_SHA().setVisible(true);
    }

    private void btn_fileActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_FileHash().setVisible(true);
    }

    private void btn_sslActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_SSL().setVisible(true);
    }

    private void btn_bcryptActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_BCrypt().setVisible(true);
    }

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_KetNoiSQL().setVisible(true);
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String[] args) {
        UiHelper.initNimbus();
        java.awt.EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
