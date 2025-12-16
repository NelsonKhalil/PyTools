package org.nelli.pytools.scenes;

import org.nelli.pytools.util.SceneManager;
import org.nelli.pytools.util.WindowSettings;

public enum Scenes {
    MAIN("main", new WindowSettings("PyTools", 960, 540)),
    MISSING_PYTHON("missing_python", new WindowSettings("Unable to function properly", 480, 270));



    private String appName;
    private WindowSettings windowSettings;
    Scenes(String appName, WindowSettings windowSettings) {
        this.appName = appName;
        this.windowSettings = windowSettings;
    }

    public void open(WindowSettings windowSettings) {
        SceneManager.setScene(this.appName, windowSettings);
    }

    public void open() {
        open(this.windowSettings);
    }

    public WindowSettings getWindowSettings() {
        return this.windowSettings;
    }
}
