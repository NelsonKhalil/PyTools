package org.nelli.pytools.scriptInputTypes;

import javafx.scene.Node;
import org.nelli.pytools.elements.IntegerField;
import org.nelli.pytools.util.ScriptInput;

import java.util.concurrent.atomic.AtomicReference;

public class IntegerScriptInputType implements ScriptInputType {
    @Override
    public String getRegex() {
        return "([+-]?\\d+)";
    }

    @Override
    public Node getElement(String name, Object defaultValue, AtomicReference<Object> value) {
        IntegerField integerField = new IntegerField();
        integerField.setStyle("-fx-background-color: #202020;");
        integerField.setPromptText(name);
        integerField.setText(String.valueOf((Integer) defaultValue));
        integerField.textProperty().addListener((obs, oldVal, newVal) -> {value.set(Integer.parseInt(newVal));});
        return integerField;
    }

    @Override
    public ScriptInput getScriptInput(String name, String value) {
        return new ScriptInput(name, Integer.parseInt(value));
    }
}
