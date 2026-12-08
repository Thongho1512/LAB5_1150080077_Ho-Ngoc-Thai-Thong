package week_05;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class DbConfigAndHistoryDaoTest {

    @AfterEach
    void cleanup() {
        DbConfig.clear();
    }

    @Test
    void dbConfigValidationAndLifecycle() {
        DbConfig.clear();
        assertFalse(DbConfig.isReady());

        assertThrows(IllegalArgumentException.class,
                () -> DbConfig.set("", 14333, "LAB5_HamBam", "lab5_user", "LabUser@2026".toCharArray()));
        assertThrows(IllegalArgumentException.class,
                () -> DbConfig.set("127.0.0.1", 0, "LAB5_HamBam", "lab5_user", "LabUser@2026".toCharArray()));
        assertThrows(IllegalArgumentException.class,
                () -> DbConfig.set("127.0.0.1", 65536, "LAB5_HamBam", "lab5_user", "LabUser@2026".toCharArray()));

        DbConfig.set("127.0.0.1", 14333, "LAB5_HamBam", "lab5_user", "LabUser@2026".toCharArray());
        assertTrue(DbConfig.isReady());

        DbConfig.clear();
        assertFalse(DbConfig.isReady());
        SQLException ex = assertThrows(SQLException.class, DbConfig::open);
        assertTrue(ex.getMessage().contains("Chưa cấu hình SQL Server"));
    }

    @Test
    void historyDaoOfflineResponsesAndEmptyModelColumns() {
        DbConfig.clear();
        assertEquals("(Chưa kết nối SQL Server - chưa lưu lịch sử)",
                HistoryDao.tryInsertDigest("MD5", "TEXT", null, "900150983cd24fb0d6963f7d28e17f72"));
        assertEquals("(Chưa kết nối SQL Server - chưa lưu lịch sử)",
                HistoryDao.tryInsertCertificate(null));

        DefaultTableModel model = HistoryDao.emptyModel();
        assertEquals(6, model.getColumnCount());
        assertEquals("Id", model.getColumnName(0));
        assertEquals("Thời gian", model.getColumnName(1));
        assertEquals("Thuật toán", model.getColumnName(2));
        assertEquals("Loại", model.getColumnName(3));
        assertEquals("Tên tệp", model.getColumnName(4));
        assertEquals("Giá trị băm", model.getColumnName(5));
        assertFalse(model.isCellEditable(0, 0));
    }
}
