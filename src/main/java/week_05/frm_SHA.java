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
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class frm_SHA extends JFrame {

    private JTextArea txt_plaintext;
    private JButton btn_sha;
    private JTextArea txt_sha1;
    private JTextArea txt_sha256;
    private JTextArea txt_sha512;
    private JLabel lbl_status;

    public frm_SHA() {
        UiHelper.initNimbus();
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("SHA Hash");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 12));
        mainPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel lblTitle = new JLabel("HỌ HÀM BĂM SHA (SHA-1, SHA-256, SHA-512)", SwingConstants.LEFT);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setPreferredSize(new Dimension(620, 34));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 0, 5, 8);
        gbc.anchor = GridBagConstraints.NORTHWEST;

        gbc.gridx = 0; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        JLabel lblPlaintext = new JLabel("Plaintext:");
        lblPlaintext.setPreferredSize(new Dimension(100, 22));
        formPanel.add(lblPlaintext, gbc);

        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        txt_plaintext = new JTextArea(2, 40);
        txt_plaintext.setLineWrap(true);
        JScrollPane spPlain = new JScrollPane(txt_plaintext);
        spPlain.setPreferredSize(new Dimension(520, 60));
        formPanel.add(spPlain, gbc);

        gbc.gridx = 1; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE;
        btn_sha = new JButton("SHA Hash");
        btn_sha.setPreferredSize(new Dimension(130, 30));
        btn_sha.addActionListener(this::btn_shaActionPerformed);
        formPanel.add(btn_sha, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        JLabel lblSha1 = new JLabel("SHA-1:");
        lblSha1.setPreferredSize(new Dimension(100, 22));
        formPanel.add(lblSha1, gbc);

        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        txt_sha1 = new JTextArea(1, 40);
        txt_sha1.setLineWrap(true);
        txt_sha1.setEditable(false);
        JScrollPane spSha1 = new JScrollPane(txt_sha1);
        spSha1.setPreferredSize(new Dimension(520, 40));
        formPanel.add(spSha1, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        JLabel lblSha256 = new JLabel("SHA-256:");
        lblSha256.setPreferredSize(new Dimension(100, 22));
        formPanel.add(lblSha256, gbc);

        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        txt_sha256 = new JTextArea(1, 40);
        txt_sha256.setLineWrap(true);
        txt_sha256.setEditable(false);
        JScrollPane spSha256 = new JScrollPane(txt_sha256);
        spSha256.setPreferredSize(new Dimension(520, 40));
        formPanel.add(spSha256, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        JLabel lblSha512 = new JLabel("SHA-512:");
        lblSha512.setPreferredSize(new Dimension(100, 22));
        formPanel.add(lblSha512, gbc);

        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        txt_sha512 = new JTextArea(2, 40);
        txt_sha512.setLineWrap(true);
        txt_sha512.setEditable(false);
        JScrollPane spSha512 = new JScrollPane(txt_sha512);
        spSha512.setPreferredSize(new Dimension(520, 60));
        formPanel.add(spSha512, gbc);

        gbc.gridx = 1; gbc.gridy = 5;
        lbl_status = new JLabel("Nhập văn bản rồi bấm SHA Hash.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        formPanel.add(lbl_status, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        setContentPane(mainPanel);
        pack();
    }

    private void btn_shaActionPerformed(java.awt.event.ActionEvent evt) {
        String text = txt_plaintext.getText();
        try {
            txt_sha1.setText(SHAUtil.sha1(text));
            txt_sha256.setText(SHAUtil.sha256(text));
            txt_sha512.setText(SHAUtil.sha512(text));
            HistoryDao.tryInsertDigest("SHA-1", "TEXT", null, txt_sha1.getText());
            HistoryDao.tryInsertDigest("SHA-512", "TEXT", null, txt_sha512.getText());
            lbl_status.setText("<html>Độ dài: 40 / 64 / 128 ký tự HEX. "
                    + HistoryDao.tryInsertDigest("SHA-256", "TEXT", null, txt_sha256.getText()) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        UiHelper.initNimbus();
        java.awt.EventQueue.invokeLater(() -> new frm_SHA().setVisible(true));
    }
}
