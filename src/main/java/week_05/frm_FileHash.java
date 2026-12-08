package week_05;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.nio.file.Path;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class frm_FileHash extends JFrame {

    private JTextField txt_path;
    private JButton btn_choose;
    private JButton btn_hash;
    private JButton btn_save;
    private JButton btn_verify;
    private JTextField txt_hash;
    private JLabel lbl_result;
    private JLabel lbl_status;

    public frm_FileHash() {
        UiHelper.initNimbus();
        initComponents();
        setLocationRelativeTo(null);
    }

    /** Tệp đang chọn; báo lỗi nếu ô đường dẫn trống. */
    private Path selectedFile() {
        if (txt_path.getText().isBlank()) {
            throw new IllegalStateException("Hãy bấm Choose File để chọn tệp.");
        }
        return Path.of(txt_path.getText().trim());
    }

    private void initComponents() {
        setTitle("File Hash - SHA-256");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 12));
        mainPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel lblTitle = new JLabel("KIỂM TRA TÍNH TOÀN VẸN TỆP (SHA-256)", SwingConstants.LEFT);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setPreferredSize(new Dimension(620, 34));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 0, 5, 8);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        JLabel lblFile = new JLabel("Tệp:");
        lblFile.setPreferredSize(new Dimension(100, 22));
        formPanel.add(lblFile, gbc);

        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        txt_path = new JTextField();
        txt_path.setPreferredSize(new Dimension(400, 28));
        btn_choose = new JButton("Choose File");
        btn_choose.setPreferredSize(new Dimension(110, 30));
        btn_choose.addActionListener(this::btn_chooseActionPerformed);
        formPanel.add(UiHelper.hRow(10, txt_path, btn_choose), gbc);

        gbc.gridx = 1; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE;
        btn_hash = new JButton("File Hash");
        btn_hash.setPreferredSize(new Dimension(110, 30));
        btn_hash.addActionListener(this::btn_hashActionPerformed);

        btn_save = new JButton("Save Hash");
        btn_save.setPreferredSize(new Dimension(110, 30));
        btn_save.addActionListener(this::btn_saveActionPerformed);

        btn_verify = new JButton("Verify Hash");
        btn_verify.setPreferredSize(new Dimension(120, 30));
        btn_verify.addActionListener(this::btn_verifyActionPerformed);

        formPanel.add(UiHelper.hRow(10, btn_hash, btn_save, btn_verify), gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        JLabel lblSha256 = new JLabel("SHA-256:");
        lblSha256.setPreferredSize(new Dimension(100, 22));
        formPanel.add(lblSha256, gbc);

        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        txt_hash = new JTextField();
        txt_hash.setEditable(false);
        txt_hash.setPreferredSize(new Dimension(520, 28));
        formPanel.add(txt_hash, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        JLabel lblKetQua = new JLabel("Kết quả:");
        lblKetQua.setPreferredSize(new Dimension(100, 22));
        formPanel.add(lblKetQua, gbc);

        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        lbl_result = new JLabel("");
        lbl_result.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lbl_result.setPreferredSize(new Dimension(300, 41));
        formPanel.add(lbl_result, gbc);

        gbc.gridx = 1; gbc.gridy = 4;
        lbl_status = new JLabel("Bấm Choose File để chọn tệp.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        formPanel.add(lbl_status, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        setContentPane(mainPanel);
        pack();
    }

    private void btn_chooseActionPerformed(java.awt.event.ActionEvent evt) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            txt_path.setText(chooser.getSelectedFile().getAbsolutePath());
            txt_hash.setText("");
            lbl_result.setText("");
        }
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Path file = selectedFile();
            String hash = FileHashUtil.sha256(file);
            txt_hash.setText(hash);
            lbl_status.setText("<html>Đã băm tệp " + file.getFileName() + ". "
                    + HistoryDao.tryInsertDigest("SHA-256", "FILE", file.getFileName().toString(), hash) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Path side = FileHashUtil.saveHash(selectedFile());
            lbl_status.setText("<html>Đã lưu " + side + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            boolean ok = FileHashUtil.verify(selectedFile());
            lbl_result.setText(ok ? "MATCH" : "MISMATCH");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
            lbl_status.setText(ok ? "Tệp KHÔNG bị thay đổi so với lúc Save Hash." : "Tệp ĐÃ BỊ THAY ĐỔI so với lúc Save Hash!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        UiHelper.initNimbus();
        java.awt.EventQueue.invokeLater(() -> new frm_FileHash().setVisible(true));
    }
}
