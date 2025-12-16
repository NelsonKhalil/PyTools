package org.nelli.pytools.scriptInputTypes;

import javafx.scene.Node;
import javafx.scene.control.TextArea;
import org.nelli.pytools.util.ScriptInput;

import java.util.concurrent.atomic.AtomicReference;

public class TextScriptInputType implements ScriptInputType {
    @Override
    public String getRegex() {
        return "[\"']{3}((?:[^\"\\\\']|\\\\.)*)[\"']{3}";
    }

    @Override
    public Node getElement(String name, Object defaultValue, AtomicReference<Object> value) {
        TextArea textArea = new TextArea();
        textArea.setPromptText(name);
        double min = 60;
        double max = 260;
        textArea.setPrefHeight(min);
        textArea.setOnMouseExited(mouseEvent -> {textArea.setPrefHeight(min);});
        textArea.setOnMouseEntered(mouseEvent -> {textArea.setPrefHeight(max);});
        textArea.setText((String) defaultValue);
        textArea.textProperty().addListener((obs, oldVal, newVal) -> {value.set(newVal);});
        return textArea;
    }

    @Override
    public ScriptInput getScriptInput(String name, String value) {
        return new ScriptInput(name, value, true);
    }
}
