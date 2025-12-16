package org.nelli.pytools.util;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class DataUtil {
    private DataUtil() {}

    public static final Path DATA_DIR = Paths.get(
            System.getProperty("user.home"), "AppData", "Roaming", "PyTools");

    public static final Path SCRIPTS_DIR = Paths.get(
            System.getProperty("user.home"), "AppData", "Roaming", "PyTools", "Scripts");

    public static List<Path> getDataFolder() {
        return FileUtil.getOrCreateFolder(DATA_DIR);
    }

    public static List<Path> getScriptsFolder() {
        return FileUtil.getOrCreateFolder(SCRIPTS_DIR);
    }

    public static String getScriptByName(String name) throws IOException {
        return FileUtil.getFileContents(SCRIPTS_DIR.resolve(name));
    }
}
