package org.nelli.pytools.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import org.nelli.pytools.Application;

import java.io.IOException;

import static org.nelli.pytools.Application.STAGE;

public class SceneManager {
    private SceneManager() {}

    public static void setScene(String appName, WindowSettings windowSettings) {
        if (STAGE == null) return;
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("/org/nelli/pytools/" + appName + "/" + appName + ".fxml"));
            Scene scene = new Scene(fxmlLoader.load(), windowSettings.getWidth(), windowSettings.getHeight());
            scene.getStylesheets().add(
                    SceneManager.class.getResource("/org/nelli/pytools/style.css").toExternalForm()
            );
            scene.getStylesheets().add(
                    SceneManager.class.getResource("/org/nelli/pytools/" + appName + "/" + appName + ".css").toExternalForm()
            );
            windowSettings.apply(STAGE);
            STAGE.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
