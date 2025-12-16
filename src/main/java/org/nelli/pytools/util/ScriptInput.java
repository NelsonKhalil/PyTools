package org.nelli.pytools.util;

import javafx.scene.Node;
import org.nelli.pytools.scriptInputTypes.ScriptInputTypes;

import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

public class ScriptInput {
    private static final Pattern regex = Pattern.compile("");

    private String name;
    private Object defaultValue;
    private AtomicReference value;
    private ScriptInputTypes type;

    public ScriptInput(String name, boolean defaultValue, boolean value) {
        this.name = name;
        this.defaultValue = defaultValue;
        this.value = ar(value);
        this.type = ScriptInputTypes.BOOLEAN;
    }
    public ScriptInput(String name, boolean defaultValue) {this(name, defaultValue, defaultValue);}

    public ScriptInput(String name, int defaultValue, int value) {
        this.name = name;
        this.defaultValue = defaultValue;
        this.value = ar(value);
        this.type = ScriptInputTypes.INTEGER;
    }
    public ScriptInput(String name, int defaultValue) {this(name, defaultValue, defaultValue);}

    public ScriptInput(String name, float defaultValue, float value) {
        this.name = name;
        this.defaultValue = defaultValue;
        this.value = ar(value);
        this.type = ScriptInputTypes.FLOAT;
    }
    public ScriptInput(String name, float defaultValue) {this(name, defaultValue, defaultValue);}

    public ScriptInput(String name, String defaultValue, String value, boolean multiline) {
        this.name = name;
        this.defaultValue = defaultValue;
        this.value = ar(value);
        if (multiline) {
            this.type = ScriptInputTypes.TEXT;
        } else {
            this.type = ScriptInputTypes.STRING;
        }
    }
    public ScriptInput(String name, String defaultValue, boolean multiline) {this(name, defaultValue, defaultValue, multiline);}

    public String getName() {
        return this.name;
    }

    public Object getDefaultValue() {
        return this.defaultValue;
    }

    public Object getValue() {
        return this.value.get();
    }

    public void setValue(Object newValue) {
        this.value.set(newValue);
    }

    public ScriptInputTypes getType() {
        return this.type;
    }

    public Node getElement() {
        return this.type.getElement(getName(), this.defaultValue, value);
    }

    private AtomicReference<Object> ar(Object value) {
        return new AtomicReference<>(value);
    }
}
