package week_05;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class HashAndDigestUtilTest {

    @Test
    void standardVectorsForAbcAndEmptyString() throws Exception {
        assertEquals("900150983cd24fb0d6963f7d28e17f72", MD5Util.md5("abc"));
        assertEquals("d41d8cd98f00b204e9800998ecf8427e", MD5Util.md5(""));
        assertEquals("a9993e364706816aba3e25717850c26c9cd0d89d", SHAUtil.sha1("abc"));
        assertEquals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad", SHAUtil.sha256("abc"));
        String sha512 = SHAUtil.sha512("abc");
        assertEquals(128, sha512.length());
        assertTrue(sha512.startsWith("ddaf35a193617aba"));
    }

    @Test
    void avalancheAndUtf8VietnameseInputs() throws Exception {
        assertNotEquals(MD5Util.md5("abc"), MD5Util.md5("abd"));
        String vn = "Văn bản tiếng Việt có dấu";
        assertEquals(HashUtil.hashText(vn, "SHA-256"), SHAUtil.sha256(vn));
        assertEquals(64, SHAUtil.sha256(vn).length());
        assertEquals("00ff", HashUtil.toHex(new byte[] {0, (byte) 255}));
    }

    @Test
    void hashFileStreamsFilesLargerThan8KbBuffer(@TempDir Path dir) throws Exception {
        Path file = dir.resolve("large.bin");
        byte[] content = "A1234567".repeat(3000).getBytes(StandardCharsets.UTF_8);
        Files.write(file, content);
        assertEquals(SHAUtil.sha256(new String(content, StandardCharsets.UTF_8)), HashUtil.hashFile(file, "SHA-256"));
    }
}
