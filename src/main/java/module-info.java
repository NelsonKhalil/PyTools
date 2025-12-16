module org.nelli.pytools {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens org.nelli.pytools to javafx.fxml;
    exports org.nelli.pytools;
    exports org.nelli.pytools.scenes;
    opens org.nelli.pytools.scenes to javafx.fxml;
}