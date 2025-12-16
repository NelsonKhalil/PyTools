package org.nelli.pytools.scriptInputTypes;

import javafx.scene.Node;
import javafx.scene.control.CheckBox;
import org.nelli.pytools.util.ScriptInput;

import java.util.concurrent.atomic.AtomicReference;

public class BooleanScriptInputType implements ScriptInputType {
    @Override
    public String getRegex() {
        return "(True|False)";
    }

    @Override
    public Node getElement(String name, Object defaultValue, AtomicReference<Object> value) {
        CheckBox checkBox = new CheckBox(name);
        checkBox.setSelected((Boolean) defaultValue);
        checkBox.selectedProperty().addListener((obs, oldVal, newVal) -> {value.set(newVal);});
        return checkBox;
    }

    @Override
    public ScriptInput getScriptInput(String name, String value) {
        return new ScriptInput(name, Boolean.parseBoolean(value));
    }
}
