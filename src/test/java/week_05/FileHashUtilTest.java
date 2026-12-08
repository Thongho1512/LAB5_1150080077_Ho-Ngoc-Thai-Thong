package week_05;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class FileHashUtilTest {

    @Test
    void saveHashCreatesSha256SumFormatAndVerifiesMatchAndMismatch(@TempDir Path dir) throws Exception {
        Path doc = dir.resolve("hopdong.txt");
        Files.writeString(doc, "Hợp đồng số 01/2026. Bên A trả cho bên B 10.000.000 đồng.", StandardCharsets.UTF_8);

        Path side = FileHashUtil.saveHash(doc);
        assertEquals(dir.resolve("hopdong.txt.sha256"), side);
        String line = Files.readString(side, StandardCharsets.UTF_8);
        assertTrue(line.matches("^[0-9a-f]{64}  hopdong\\.txt\\R?$"));
        assertTrue(FileHashUtil.verify(doc));

        Files.writeString(doc, "Hợp đồng số 01/2026. Bên A trả cho bên B 90.000.000 đồng.", StandardCharsets.UTF_8);
        assertFalse(FileHashUtil.verify(doc));
    }

    @Test
    void verifyAcceptsUppercaseSidecarAndRejectsMissingSidecar(@TempDir Path dir) throws Exception {
        Path doc = dir.resolve("note.txt");
        Files.writeString(doc, "abc", StandardCharsets.UTF_8);

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> FileHashUtil.verify(doc));
        assertTrue(ex.getMessage().contains("note.txt.sha256"));

        Path side = FileHashUtil.sidecar(doc);
        Files.writeString(side, "  " + FileHashUtil.sha256(doc).toUpperCase() + "  note.txt\n", StandardCharsets.UTF_8);
        assertTrue(FileHashUtil.verify(doc));
    }
}
