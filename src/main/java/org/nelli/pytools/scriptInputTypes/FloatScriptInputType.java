package org.nelli.pytools.scriptInputTypes;

import javafx.scene.Node;
import org.nelli.pytools.elements.FloatField;
import org.nelli.pytools.util.ScriptInput;

import java.util.concurrent.atomic.AtomicReference;

public class FloatScriptInputType implements ScriptInputType {
    @Override
    public String getRegex() {
        return "([+-]?(\\d+\\.\\d*|\\.\\d+|\\d+))";
    }

    @Override
    public Node getElement(String name, Object defaultValue, AtomicReference<Object> value) {
        FloatField floatField = new FloatField();
        floatField.setStyle("-fx-background-color: #202020;");
        floatField.setPromptText(name);
        floatField.setText(String.valueOf((Float) defaultValue));
        floatField.textProperty().addListener((obs, oldVal, newVal) -> {value.set(Float.parseFloat(newVal));});
        return floatField;
    }

    @Override
    public ScriptInput getScriptInput(String name, String value) {
        return new ScriptInput(name, Float.parseFloat(value));
    }
}
