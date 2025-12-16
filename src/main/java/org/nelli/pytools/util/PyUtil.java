package org.nelli.pytools.util;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

public class PyUtil {
    private PyUtil() {}


    public static boolean pythonAvalible;
    public static String pythonName;

    public static void initialize() {
        pythonName = getPythonName();
        pythonAvalible = pythonName != null;
    }

    public static List<String> executePythonCmd(String... lines) {
        try {
            String[] pythonCmd = {"python"};
            Process process = Runtime.getRuntime().exec(pythonCmd);

            try (var writer = new OutputStreamWriter(process.getOutputStream())) {
                for (String line : lines) {
                    writer.write(line);
                    writer.write("\n");
                }
                writer.flush();
            }

            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(process.getInputStream()));

            List<String> outputLines = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                outputLines.add(line);
            }

            process.waitFor();
            return outputLines;

        } catch (Exception e) {
            return null;
        }
    }

    public static String getPythonName() {
        if (pythonNameAvalible("python")) return "python";
        if (pythonNameAvalible("python3")) return "python3";
        return null;
    }

    public static Boolean pythonNameAvalible(String pytonName) {
        BufferedReader reader = executeShellCmd(pytonName, "--version");
        for (String line : reader.lines().toList()) {
            if (line.toLowerCase().contains("python")) return true;
        }
        return false;
    }

    private static BufferedReader executeShellCmd(String... command) {
        try {
            Process process = Runtime.getRuntime().exec(command);

            return new BufferedReader(
                    new InputStreamReader(process.getInputStream()));
        } catch (Exception e){
            return null;
        }
    }
}
