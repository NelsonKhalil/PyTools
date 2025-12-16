package org.nelli.pytools.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FileUtil {
    private FileUtil() {}

    public static List<Path> getFolderContents(Path folderPath) throws IOException {
        if (!Files.exists(folderPath) || !Files.isDirectory(folderPath)) {
            throw new IOException("Folder does not exist: " + folderPath);
        }
        try (Stream<Path> stream = Files.list(folderPath)) {
            return stream.collect(Collectors.toList());
        }
    }

    public static List<Path> getOrCreateFolder(Path folderPath) {
        try {
            return getFolderContents(folderPath);
        } catch (IOException e) {
            try {
                createFolder(folderPath);
            } catch (IOException ignored) {}
            return new ArrayList<>();
        }
    }

    public static String getFileContents(Path filePath) throws IOException {
        if (!Files.exists(filePath) || !Files.isRegularFile(filePath)) {
            throw new IOException("File does not exsist: " + filePath);
        }
        return Files.readString(filePath);
    }

    public static void createFile(Path path) throws IOException {
        Files.createFile(path);
    }

    public static void createFolder(Path path) throws IOException {
        Files.createDirectories(path);
    }

    public static void deleteFile(Path path) throws IOException {
        Files.deleteIfExists(path);
    }
}
