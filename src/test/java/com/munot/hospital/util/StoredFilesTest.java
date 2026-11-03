package com.munot.hospital.util;

import org.junit.jupiter.api.Test;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class StoredFilesTest {
    private final Path root = Path.of("/data/uploads");

    @Test
    void resolvesInsideTheUploadFolderPerPatient() {
        assertEquals(root.resolve("9").resolve("abc.pdf"), StoredFiles.resolve(root, 9L, "abc.pdf"));
    }

    @Test
    void refusesNamesThatEscapeTheFolder() {
        assertNull(StoredFiles.resolve(root, 9L, "../../etc/passwd"));
        assertNull(StoredFiles.resolve(root, 9L, "../10/other.pdf")); // another patient's folder is still inside root, but never via ".." from here
        assertNull(StoredFiles.resolve(root, 9L, ".."));
        assertNull(StoredFiles.resolve(root, 9L, "/etc/passwd"));
    }

    @Test
    void refusesMissingParts() {
        assertNull(StoredFiles.resolve(root, 9L, null));
        assertNull(StoredFiles.resolve(root, 9L, "  "));
        assertNull(StoredFiles.resolve(root, null, "a.pdf"));
        assertNull(StoredFiles.resolve(null, 9L, "a.pdf"));
    }

    @Test
    void theResolvedPathCanBeRemovedAndRemovingTwiceIsHarmless() throws Exception {
        Path tmp = Files.createTempDirectory("uploads");
        Files.createDirectories(tmp.resolve("9"));
        Path f = Files.writeString(tmp.resolve("9").resolve("x.pdf"), "%PDF");
        Path resolved = StoredFiles.resolve(tmp, 9L, "x.pdf");
        assertEquals(f.toAbsolutePath().normalize(), resolved);
        assertTrue(Files.deleteIfExists(resolved));
        assertFalse(Files.deleteIfExists(resolved));
    }
}
