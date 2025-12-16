package org.nelli.pytools;

import javafx.stage.Stage;
import org.nelli.pytools.scenes.Scenes;
import org.nelli.pytools.util.PyUtil;

public class Application extends javafx.application.Application {
    public static Stage STAGE = null;

    @Override
    public void start(Stage stage) {
        STAGE = stage;

        boolean hasPython = !PyUtil.pythonAvalible;

        if (hasPython) {
            Scenes.MISSING_PYTHON.open();
        } else {
            Scenes.MAIN.open();
        }

        stage.show();
    }

    public static void main(String[] args) {
        PyUtil.initialize();
        launch();
    }
}