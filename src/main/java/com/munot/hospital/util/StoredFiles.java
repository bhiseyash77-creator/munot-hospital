package com.munot.hospital.util;

import java.nio.file.Path;

/** Resolves where an uploaded document lives on disk, and refuses anything that would point outside the upload folder. */
public final class StoredFiles {
    private StoredFiles() {}

    /** {@code <root>/<patientId>/<storedName>}, or null if the result would not stay inside that patient's own folder (e.g. a name containing ".."). */
    public static Path resolve(Path root, Long patientId, String storedName) {
        if (root == null || patientId == null || storedName == null || storedName.isBlank()) return null;
        Path patientDir = root.toAbsolutePath().normalize().resolve(String.valueOf(patientId)).normalize();
        Path file = patientDir.resolve(storedName).normalize();
        return file.startsWith(patientDir) && !file.equals(patientDir) ? file : null;
    }
}
