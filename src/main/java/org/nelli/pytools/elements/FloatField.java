package org.nelli.pytools.elements;

import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;

import java.util.function.UnaryOperator;

public class FloatField extends TextField {
    public FloatField() {
        UnaryOperator<TextFormatter.Change> floatFilter = change -> {
            String newText = change.getControlNewText();
            if (newText.isEmpty() || newText.matches("[+-]?\\d*(\\.\\d*)?")) {
                return change;
            }
            return null;
        };

        this.setTextFormatter(new TextFormatter<>(floatFilter));
    }
}
