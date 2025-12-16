package org.nelli.pytools.elements;

import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;

import java.util.function.UnaryOperator;

public class IntegerField extends TextField {
    public IntegerField() {
        // Allow only integers (optional minus sign)
        UnaryOperator<TextFormatter.Change> integerFilter = change -> {
            String newText = change.getControlNewText();
            if (newText.isEmpty() || newText.matches("[+-]?\\d*")) {
                return change;
            }
            return null;
        };

        this.setTextFormatter(new TextFormatter<>(integerFilter));
    }
}
