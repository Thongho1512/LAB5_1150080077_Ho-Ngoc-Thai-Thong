package week_05;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Component;
import java.awt.Container;
import java.awt.GraphicsEnvironment;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class FormsSmokeTest {

    @Test
    void coreFormsInstantiateWithExactTitlesFieldsAndCloseOps() throws Exception {
        Assumptions.assumeFalse(GraphicsEnvironment.isHeadless(), "Headless environment");
        DbConfig.clear();

        SwingUtilities.invokeAndWait(() -> {
            frm_KetNoiSQL sql = new frm_KetNoiSQL();
            try {
                assertForm(sql, "Kết nối Microsoft SQL Server", JFrame.DISPOSE_ON_CLOSE);
                assertEquals("127.0.0.1", field(sql, "txt_server", JTextField.class).getText());
                assertEquals("14333", field(sql, "txt_port", JTextField.class).getText());
                assertEquals("LAB5_HamBam", field(sql, "txt_database", JTextField.class).getText());
                assertEquals("lab5_user", field(sql, "txt_user", JTextField.class).getText());
                assertEquals("Chưa kết nối.", field(sql, "lbl_status", JLabel.class).getText());
            } finally {
                sql.dispose();
            }

            frm_LichSu lichSu = new frm_LichSu();
            try {
                assertForm(lichSu, "Lịch sử thao tác (SQL Server)", JFrame.DISPOSE_ON_CLOSE);
                assertEquals(6, field(lichSu, "tbl_history", JTable.class).getColumnCount());
                assertNotNull(field(lichSu, "btn_refresh", JButton.class));
            } finally {
                lichSu.dispose();
            }

            frm_MD5 md5 = new frm_MD5();
            try {
                assertForm(md5, "MD5 Hash", JFrame.DISPOSE_ON_CLOSE);
                assertFalse(field(md5, "txt_hash", JTextField.class).isEditable());
                assertTrue(field(md5, "txt_plaintext", JTextArea.class).getLineWrap());
            } finally {
                md5.dispose();
            }

            frm_SHA sha = new frm_SHA();
            try {
                assertForm(sha, "SHA Hash", JFrame.DISPOSE_ON_CLOSE);
                assertFalse(field(sha, "txt_sha1", JTextArea.class).isEditable());
                assertFalse(field(sha, "txt_sha256", JTextArea.class).isEditable());
                assertFalse(field(sha, "txt_sha512", JTextArea.class).isEditable());
            } finally {
                sha.dispose();
            }

            frm_FileHash fh = new frm_FileHash();
            try {
                assertForm(fh, "File Hash - SHA-256", JFrame.DISPOSE_ON_CLOSE);
                assertFalse(field(fh, "txt_hash", JTextField.class).isEditable());
            } finally {
                fh.dispose();
            }
        });
    }

    @Test
    void md5AndShaFormsComputeStandardDigestsOnClick() throws Exception {
        Assumptions.assumeFalse(GraphicsEnvironment.isHeadless(), "Headless environment");
        DbConfig.clear();

        SwingUtilities.invokeAndWait(() -> {
            frm_MD5 md5 = new frm_MD5();
            try {
                field(md5, "txt_plaintext", JTextArea.class).setText("abc");
                field(md5, "btn_md5", JButton.class).doClick();
                assertEquals("900150983cd24fb0d6963f7d28e17f72", field(md5, "txt_hash", JTextField.class).getText());
                assertTrue(field(md5, "lbl_status", JLabel.class).getText().contains("32 ký tự HEX"));
            } finally {
                md5.dispose();
            }

            frm_SHA sha = new frm_SHA();
            try {
                field(sha, "txt_plaintext", JTextArea.class).setText("abc");
                field(sha, "btn_sha", JButton.class).doClick();
                assertEquals("a9993e364706816aba3e25717850c26c9cd0d89d", field(sha, "txt_sha1", JTextArea.class).getText());
                assertEquals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad",
                        field(sha, "txt_sha256", JTextArea.class).getText());
                assertTrue(field(sha, "txt_sha512", JTextArea.class).getText().startsWith("ddaf35a193617aba"));
            } finally {
                sha.dispose();
            }
        });
    }

    @Test
    void fileHashFormHashesSavesAndVerifiesMatchThenMismatch(@TempDir Path dir) throws Exception {
        Assumptions.assumeFalse(GraphicsEnvironment.isHeadless(), "Headless environment");
        DbConfig.clear();
        Path doc = dir.resolve("hopdong.txt");
        Files.writeString(doc, "Hợp đồng số 01/2026. Bên A trả cho bên B 10.000.000 đồng.", StandardCharsets.UTF_8);

        SwingUtilities.invokeAndWait(() -> {
            frm_FileHash fh = new frm_FileHash();
            try {
                field(fh, "txt_path", JTextField.class).setText(doc.toString());
                field(fh, "btn_hash", JButton.class).doClick();
                assertEquals(64, field(fh, "txt_hash", JTextField.class).getText().length());

                field(fh, "btn_save", JButton.class).doClick();
                assertTrue(Files.exists(dir.resolve("hopdong.txt.sha256")));

                field(fh, "btn_verify", JButton.class).doClick();
                assertEquals("MATCH", field(fh, "lbl_result", JLabel.class).getText());
            } finally {
                fh.dispose();
            }
        });

        Files.writeString(doc, "Hợp đồng số 01/2026. Bên A trả cho bên B 90.000.000 đồng.", StandardCharsets.UTF_8);

        SwingUtilities.invokeAndWait(() -> {
            frm_FileHash fh = new frm_FileHash();
            try {
                field(fh, "txt_path", JTextField.class).setText(doc.toString());
                field(fh, "btn_verify", JButton.class).doClick();
                assertEquals("MISMATCH", field(fh, "lbl_result", JLabel.class).getText());
            } finally {
                fh.dispose();
            }
        });
    }

    @Test
    void sslBcryptAndMenuFormsWorkAsSpecified() throws Exception {
        Assumptions.assumeFalse(GraphicsEnvironment.isHeadless(), "Headless environment");
        DbConfig.clear();

        SwingUtilities.invokeAndWait(() -> {
            frm_SSL ssl = new frm_SSL();
            try {
                assertForm(ssl, "X.509 Certificate", JFrame.DISPOSE_ON_CLOSE);
                assertEquals("lab5.local", field(ssl, "txt_cn", JTextField.class).getText());
                assertEquals("Truong Dai hoc", field(ssl, "txt_o", JTextField.class).getText());
                assertEquals("Khoa CNTT", field(ssl, "txt_ou", JTextField.class).getText());
                assertEquals("Ho Chi Minh", field(ssl, "txt_l", JTextField.class).getText());
                assertEquals("Ho Chi Minh", field(ssl, "txt_st", JTextField.class).getText());
                assertEquals("VN", field(ssl, "txt_c", JTextField.class).getText());
                assertTrue(field(ssl, "txt_info", JTextArea.class).getLineWrap());
                assertFalse(field(ssl, "txt_info", JTextArea.class).isEditable());
                assertFalse(field(ssl, "txt_certificate", JTextArea.class).getLineWrap());
                assertFalse(field(ssl, "txt_certificate", JTextArea.class).isEditable());

                field(ssl, "btn_generate", JButton.class).doClick();
                assertTrue(field(ssl, "txt_info", JTextArea.class).getText().contains("SHA256withRSA"));
                assertTrue(field(ssl, "txt_certificate", JTextArea.class).getText().startsWith("-----BEGIN CERTIFICATE-----"));
                assertTrue(field(ssl, "lbl_status", JLabel.class).getText().contains("Đã tạo chứng chỉ."));
            } finally {
                ssl.dispose();
            }

            frm_BCrypt bcrypt = new frm_BCrypt();
            try {
                assertForm(bcrypt, "BCrypt Password", JFrame.DISPOSE_ON_CLOSE);
                assertEquals("sinhvien01", field(bcrypt, "txt_user", JTextField.class).getText());
                field(bcrypt, "txt_password", JPasswordField.class).setText("MatKhau@123");
                field(bcrypt, "btn_hash", JButton.class).doClick();
                assertTrue(field(bcrypt, "txt_hash", JTextArea.class).getText().startsWith("$2a$12$"));

                field(bcrypt, "btn_verify", JButton.class).doClick();
                assertEquals("ĐÚNG mật khẩu", field(bcrypt, "lbl_result", JLabel.class).getText());

                field(bcrypt, "txt_password", JPasswordField.class).setText("MatKhau@124");
                field(bcrypt, "btn_verify", JButton.class).doClick();
                assertEquals("SAI mật khẩu", field(bcrypt, "lbl_result", JLabel.class).getText());
            } finally {
                bcrypt.dispose();
            }

            frm_Menu menu = new frm_Menu();
            try {
                assertForm(menu, "LAB 5 - Hàm băm", JFrame.EXIT_ON_CLOSE);
                assertEquals("5.1 MD5", field(menu, "btn_md5", JButton.class).getText());
                assertEquals("5.2 SHA", field(menu, "btn_sha", JButton.class).getText());
                assertEquals("5.3 File Hash", field(menu, "btn_file", JButton.class).getText());
                assertEquals("5.4 Chứng chỉ X.509", field(menu, "btn_ssl", JButton.class).getText());
                assertEquals("5.5 BCrypt", field(menu, "btn_bcrypt", JButton.class).getText());
                assertEquals("Kết nối SQL Server", field(menu, "btn_sql", JButton.class).getText());
                assertEquals("Xem lịch sử băm", field(menu, "btn_history", JButton.class).getText());
            } finally {
                menu.dispose();
            }
        });
    }

    private static void assertForm(JFrame frame, String expectedTitle, int expectedCloseOp) {
        assertEquals(expectedTitle, frame.getTitle());
        assertEquals(expectedCloseOp, frame.getDefaultCloseOperation());
    }

    private static <T> T field(Object target, String name, Class<T> type) {
        try {
            Field f = target.getClass().getDeclaredField(name);
            f.setAccessible(true);
            return type.cast(f.get(target));
        } catch (ReflectiveOperationException ex) {
            throw new AssertionError("Missing or inaccessible field: " + name, ex);
        }
    }

    @SuppressWarnings("unused")
    private static <T extends Component> List<T> findAll(Container root, Class<T> type) {
        List<T> out = new ArrayList<>();
        for (Component c : root.getComponents()) {
            if (type.isInstance(c)) {
                out.add(type.cast(c));
            }
            if (c instanceof Container child) {
                out.addAll(findAll(child, type));
            }
        }
        return out;
    }

    @SuppressWarnings("unused")
    private static AbstractButton findButton(Container root, String text) {
        return findAll(root, AbstractButton.class).stream()
                .filter(b -> text.equals(b.getText()))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Button not found: " + text));
    }
}
