package org.nelli.pytools.util;

import javafx.scene.shape.SVGPath;
import org.nelli.pytools.scriptInputTypes.ScriptInputTypes;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;

public class Script {
    private String code;

    public Script(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public List<String> getLines() {
        return List.of(code.split("\n"));
    }

    public String getTitle() {
        String line = getLines().get(0);
        if (line.startsWith("##")) {
            line = line.replaceFirst("##", "").strip();
            return line;
        }
        return "Untitled";
    }

    public String getDescription() {
        String line = getLines().get(1);
        if (line.startsWith("##")) {
            line = line.replaceFirst("##", "").strip();
            return line;
        }
        return "No Description";
    }

    public List<ScriptInput> getInputs() {
        List<ScriptInput> inputs = new ArrayList<>();
        getLines().forEach((line) -> {
            if (line.matches("^#.*")) return;
            for (ScriptInputTypes type : ScriptInputTypes.values()) {
                Matcher matcher = type.getFullPattern().matcher(line);
                if (!matcher.find()) continue;
                String name = matcher.group(1);
                String value = matcher.group(2);

                inputs.add(type.getScriptInput(name, value));

                return;
            }
        });
        return inputs;
    }
}
