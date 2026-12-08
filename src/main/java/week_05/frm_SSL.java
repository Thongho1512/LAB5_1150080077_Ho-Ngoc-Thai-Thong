package week_05;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.security.cert.X509Certificate;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class frm_SSL extends JFrame {

    private X509Certificate certificate; // chứng chỉ vừa tạo

    private JTextField txt_cn;
    private JTextField txt_o;
    private JTextField txt_ou;
    private JTextField txt_l;
    private JTextField txt_st;
    private JTextField txt_c;
    private JButton btn_generate;
    private JButton btn_save;
    private JTextArea txt_info;
    private JTextArea txt_certificate;
    private JLabel lbl_status;

    public frm_SSL() {
        UiHelper.initNimbus();
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("X.509 Certificate");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 12));
        mainPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel lblTitle = new JLabel("CHỨNG CHỈ X.509 TỰ KÝ (RSA 2048 + SHA256withRSA)", SwingConstants.LEFT);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setPreferredSize(new Dimension(640, 34));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 0, 5, 8);
        gbc.anchor = GridBagConstraints.WEST;

        // Row 0: CN + O
        gbc.gridx = 0; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        JLabel lblCn = new JLabel("CN (tên miền):");
        lblCn.setPreferredSize(new Dimension(100, 22));
        formPanel.add(lblCn, gbc);

        gbc.gridx = 1;
        txt_cn = new JTextField("lab5.local");
        txt_cn.setPreferredSize(new Dimension(200, 28));
        formPanel.add(txt_cn, gbc);

        gbc.gridx = 2;
        JLabel lblO = new JLabel("O (tổ chức):");
        lblO.setPreferredSize(new Dimension(90, 22));
        formPanel.add(lblO, gbc);

        gbc.gridx = 3;
        txt_o = new JTextField("Truong Dai hoc");
        txt_o.setPreferredSize(new Dimension(230, 28));
        formPanel.add(txt_o, gbc);

        // Row 1: OU + L
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel lblOu = new JLabel("OU (đơn vị):");
        lblOu.setPreferredSize(new Dimension(100, 22));
        formPanel.add(lblOu, gbc);

        gbc.gridx = 1;
        txt_ou = new JTextField("Khoa CNTT");
        txt_ou.setPreferredSize(new Dimension(200, 28));
        formPanel.add(txt_ou, gbc);

        gbc.gridx = 2;
        JLabel lblL = new JLabel("L (thành phố):");
        lblL.setPreferredSize(new Dimension(90, 22));
        formPanel.add(lblL, gbc);

        gbc.gridx = 3;
        txt_l = new JTextField("Ho Chi Minh");
        txt_l.setPreferredSize(new Dimension(230, 28));
        formPanel.add(txt_l, gbc);

        // Row 2: ST + C
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel lblSt = new JLabel("ST (tỉnh):");
        lblSt.setPreferredSize(new Dimension(100, 22));
        formPanel.add(lblSt, gbc);

        gbc.gridx = 1;
        txt_st = new JTextField("Ho Chi Minh");
        txt_st.setPreferredSize(new Dimension(200, 28));
        formPanel.add(txt_st, gbc);

        gbc.gridx = 2;
        JLabel lblC = new JLabel("C (quốc gia):");
        lblC.setPreferredSize(new Dimension(90, 22));
        formPanel.add(lblC, gbc);

        gbc.gridx = 3;
        txt_c = new JTextField("VN");
        txt_c.setPreferredSize(new Dimension(60, 28));
        formPanel.add(txt_c, gbc);

        // Row 3: Buttons
        gbc.gridx = 1; gbc.gridy = 3; gbc.gridwidth = 3;
        btn_generate = new JButton("Generate Certificate");
        btn_generate.setPreferredSize(new Dimension(180, 30));
        btn_generate.addActionListener(this::btn_generateActionPerformed);

        btn_save = new JButton("Save Certificate");
        btn_save.setPreferredSize(new Dimension(160, 30));
        btn_save.addActionListener(this::btn_saveActionPerformed);

        formPanel.add(UiHelper.hRow(10, btn_generate, btn_save), gbc);

        // Row 4: Info
        gbc.gridwidth = 1; gbc.gridx = 0; gbc.gridy = 4; gbc.anchor = GridBagConstraints.NORTHWEST;
        JLabel lblInfo = new JLabel("Thông tin:");
        lblInfo.setPreferredSize(new Dimension(100, 22));
        formPanel.add(lblInfo, gbc);

        gbc.gridx = 1; gbc.gridwidth = 3; gbc.fill = GridBagConstraints.HORIZONTAL;
        txt_info = new JTextArea(6, 45);
        txt_info.setLineWrap(true);
        txt_info.setEditable(false);
        JScrollPane spInfo = new JScrollPane(txt_info);
        spInfo.setPreferredSize(new Dimension(540, 110));
        formPanel.add(spInfo, gbc);

        // Row 5: PEM
        gbc.gridwidth = 1; gbc.gridx = 0; gbc.gridy = 5; gbc.fill = GridBagConstraints.NONE;
        JLabel lblPem = new JLabel("PEM:");
        lblPem.setPreferredSize(new Dimension(100, 22));
        formPanel.add(lblPem, gbc);

        gbc.gridx = 1; gbc.gridwidth = 3; gbc.fill = GridBagConstraints.HORIZONTAL;
        txt_certificate = new JTextArea(8, 45);
        txt_certificate.setLineWrap(false);
        txt_certificate.setEditable(false);
        JScrollPane spCert = new JScrollPane(txt_certificate);
        spCert.setPreferredSize(new Dimension(540, 150));
        formPanel.add(spCert, gbc);

        // Row 6: Status
        gbc.gridx = 1; gbc.gridy = 6; gbc.gridwidth = 3;
        lbl_status = new JLabel("Nhập thông tin rồi bấm Generate Certificate.");
        lbl_status.setPreferredSize(new Dimension(540, 36));
        formPanel.add(lbl_status, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        setContentPane(mainPanel);
        pack();
    }

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            certificate = SSLUtil.generate(txt_cn.getText(), txt_o.getText(), txt_ou.getText(),
                    txt_l.getText(), txt_st.getText(), txt_c.getText());
            txt_info.setText(SSLUtil.describe(certificate));
            txt_info.setCaretPosition(0);
            txt_certificate.setText(SSLUtil.toPem(certificate));
            txt_certificate.setCaretPosition(0);
            lbl_status.setText("<html>Đã tạo chứng chỉ. " + HistoryDao.tryInsertCertificate(certificate) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tạo được chứng chỉ: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        if (certificate == null) {
            JOptionPane.showMessageDialog(this, "Hãy Generate Certificate trước.");
            return;
        }
        String path = FileTextIO.saveString(this, txt_certificate.getText(), "lab5_certificate.pem.txt");
        if (path != null) {
            lbl_status.setText("<html>Đã lưu chứng chỉ PEM: " + path + "</html>");
        }
    }

    public static void main(String[] args) {
        UiHelper.initNimbus();
        java.awt.EventQueue.invokeLater(() -> new frm_SSL().setVisible(true));
    }
}
