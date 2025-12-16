package org.nelli.pytools.scriptInputTypes;


import javafx.scene.Node;
import org.nelli.pytools.util.ScriptInput;

import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

public enum ScriptInputTypes {
    BOOLEAN(new BooleanScriptInputType()),
    INTEGER(new IntegerScriptInputType()),
    FLOAT(new FloatScriptInputType()),
    STRING(new StringScriptInputType()),
    TEXT(new TextScriptInputType());





    private ScriptInputType inputType;
    private Pattern pattern;
    private Pattern fullPattern;
    ScriptInputTypes(ScriptInputType inputType) {
        this.inputType = inputType;
        this.pattern = inputType.getRegexPattern();
        this.fullPattern = inputType.getFullRegexPattern();
    }

    public Pattern getPattern() {
        return this.pattern;
    }

    public Pattern getFullPattern() {
        return this.fullPattern;
    }
    
    public Node getElement(String name, Object defaultValue, AtomicReference<Object> value) {
        return inputType.getElement(name, defaultValue, value);
    }

    public ScriptInput getScriptInput(String name, String value) {
        return inputType.getScriptInput(name, value);
    }
}
