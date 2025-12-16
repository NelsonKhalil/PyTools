package org.nelli.pytools.scriptInputTypes;

import javafx.scene.Node;
import org.nelli.pytools.util.ScriptInput;

import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

public interface ScriptInputType {
    String getRegex();
    Node getElement(String name, Object defaultValue, AtomicReference<Object> value);
    ScriptInput getScriptInput(String name, String value);
    default Pattern getRegexPattern() {
        return Pattern.compile(getRegex());
    }
    default String getFullRegex() {
        return "^ *([A-Za-z_][A-Za-z0-9_]*) *= *" + getRegex() + " *###";
    }
    default Pattern getFullRegexPattern() {
        return Pattern.compile(getFullRegex());
    }
}
