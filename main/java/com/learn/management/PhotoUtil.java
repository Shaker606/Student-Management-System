package com.learn.management;

import jakarta.servlet.http.Part;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
import java.util.regex.Pattern;

public class PhotoUtil {

    public static final long MAX_SIZE = 2L * 1024 * 1024;
    private static final Path DIR = Paths.get(System.getProperty("user.home"), "sms-photos");
    private static final Pattern SAFE_NAME = Pattern.compile("^[0-9a-fA-F\\-]{36}\\.(jpg|png)$");

    private static Path dir() throws IOException {
        Files.createDirectories(DIR);
        return DIR;
    }

    public static String save(Part part) throws IOException {
        if (part == null || part.getSize() == 0) {
            return null;
        }
        if (part.getSize() > MAX_SIZE) {
            throw new IllegalArgumentException("Photo must be 2 MB or smaller.");
        }

        byte[] head = new byte[8];
        int n;
        try (InputStream in = part.getInputStream()) {
            n = in.readNBytes(head, 0, 8);
        }
        String ext = detectExtension(head, n);
        if (ext == null) {
            throw new IllegalArgumentException("Only JPG or PNG photos are allowed.");
        }

        String name = UUID.randomUUID() + ext;
        try (InputStream in = part.getInputStream()) {
            Files.copy(in, dir().resolve(name), StandardCopyOption.REPLACE_EXISTING);
        }
        return name;
    }

    public static Path resolve(String filename) throws IOException {
        if (filename == null || !SAFE_NAME.matcher(filename).matches()) {
            return null;
        }
        return dir().resolve(filename);
    }

    public static void delete(String filename) {
        try {
            Path p = resolve(filename);
            if (p != null) {
                Files.deleteIfExists(p);
            }
        } catch (IOException e) {
            // ignore: a leftover file is harmless
        }
    }

    private static String detectExtension(byte[] h, int n) {
        if (n >= 3 && (h[0] & 0xFF) == 0xFF && (h[1] & 0xFF) == 0xD8 && (h[2] & 0xFF) == 0xFF) {
            return ".jpg";
        }
        if (n >= 4 && (h[0] & 0xFF) == 0x89 && h[1] == 0x50 && h[2] == 0x4E && h[3] == 0x47) {
            return ".png";
        }
        return null;
    }
}