package week_05;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BCryptAndUserDaoTest {

    @Test
    void hashUsesCost12DistinctSaltsAndVerifiesCorrectly() {
        assertEquals(12, BCryptUtil.COST);
        String h1 = BCryptUtil.hash("MatKhau@123");
        String h2 = BCryptUtil.hash("MatKhau@123");

        assertEquals(60, h1.length());
        assertTrue(h1.startsWith("$2a$12$"));
        assertNotEquals(h1, h2);
        assertTrue(BCryptUtil.verify("MatKhau@123", h1));
        assertTrue(BCryptUtil.verify("MatKhau@123", h2));
        assertFalse(BCryptUtil.verify("MatKhau@124", h1));
    }

    @Test
    void rejectsShortPasswordInvalidHashAndBlankUsername() {
        IllegalArgumentException shortEx = assertThrows(IllegalArgumentException.class, () -> BCryptUtil.hash("1234567"));
        assertTrue(shortEx.getMessage().contains("8 ký tự"));

        assertThrows(IllegalArgumentException.class, () -> BCryptUtil.verify("MatKhau@123", null));
        assertThrows(IllegalArgumentException.class, () -> BCryptUtil.verify("MatKhau@123", "not-bcrypt"));
        assertThrows(IllegalArgumentException.class, () -> BCryptUtil.verify("MatKhau@123", "$2"));
        assertThrows(IllegalArgumentException.class, () -> BCryptUtil.verify("MatKhau@123", "$2a$12$short"));
        assertThrows(IllegalArgumentException.class, () -> BCryptUtil.verify(null, BCryptUtil.hash("MatKhau@123")));
        assertThrows(IllegalArgumentException.class, () -> UserDao.register("  ", "MatKhau@123"));
        DbConfig.clear();
        assertThrows(IllegalArgumentException.class, () -> UserDao.register("alice", "123"));
    }
}
