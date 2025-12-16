package org.nelli.pytools.scenes;

import javafx.application.Platform;

import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

public class MissingPythonController {
    public void openDownload() {
        try {
            Desktop.getDesktop().browse(new URI("https://python.org"));
        } catch (URISyntaxException | IOException e) {
            e.printStackTrace();
        }

    }

    public void closeProgram() {
        Platform.exit();
    }
}
