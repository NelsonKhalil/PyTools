package org.nelli.pytools.scriptInputTypes;

import javafx.scene.Node;
import javafx.scene.control.TextField;
import org.nelli.pytools.util.ScriptInput;

import java.util.concurrent.atomic.AtomicReference;

public class StringScriptInputType implements ScriptInputType {
    @Override
    public String getRegex() {
        return "[\"']((?:[^\"\\\\']|\\\\.)*)[\"']";
    }

    @Override
    public Node getElement(String name, Object defaultValue, AtomicReference<Object> value) {
        TextField textField = new TextField();
        textField.setStyle("-fx-background-color: #202020;");
        textField.setPromptText(name);
        textField.setText((String) defaultValue);
        textField.textProperty().addListener((obs, oldVal, newVal) -> {value.set(newVal);});
        return textField;
    }

    @Override
    public ScriptInput getScriptInput(String name, String value) {
        return new ScriptInput(name, value, false);
    }
}
