package org.nelli.pytools.scenes;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.*;
import javafx.scene.effect.Effect;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import org.nelli.pytools.util.DataUtil;
import org.nelli.pytools.util.PyUtil;
import org.nelli.pytools.util.Script;
import org.nelli.pytools.util.ScriptInput;

import java.awt.*;
import java.io.IOException;
import java.util.List;

public class MainController {
    @FXML
    private TextField scriptSearch;
    @FXML
    private Label scriptTitle;
    @FXML
    private Label scriptDescription;
    @FXML
    private TextArea codeArea;
    @FXML
    private VBox sidebar;
    @FXML
    private ListView<Script> scriptList;
    @FXML
    private VBox mainArea;
    @FXML
    private Button runButton;
    @FXML
    private TextArea outputArea;
    @FXML
    private FlowPane inputArea;

    private List<ScriptInput> inputList;

    public void initialize() {
        SplitPane.setResizableWithParent(sidebar, false);

        scriptList.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        scriptList.setCellFactory(scriptListView -> new ListCell<Script>() {
            @Override
            protected void updateItem(Script item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                } else {
                    String title = item.getTitle();

                    setText(title);
                    if (isSelected())
                        setStyle("-fx-font-weight: bold;");
                    else
                        setStyle("");
                }
            }
        });
        scriptList.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal == null) return;
            scriptTitle.setText(newVal.getTitle());
            scriptDescription.setText(newVal.getDescription());
            codeArea.setText(newVal.getCode());

            inputArea.getChildren().clear();

            this.inputList = newVal.getInputs();
            this.inputList.forEach((value) -> {
                Node element = value.getElement();
                if (element == null) return;
                inputArea.getChildren().add(element);
            });
        });

        scriptSearch.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal == null) return;
            reloadScriptsList(newVal);
        });

        reloadScriptsList();
    }

    public void reloadScriptsList(String search) {
        scriptList.getItems().clear();
        DataUtil.getScriptsFolder().forEach((item) -> {
            String scriptName = item.toFile().getName();
            try {
                Script script = new Script(DataUtil.getScriptByName(scriptName));
                if (!script.getTitle().toLowerCase().startsWith(search.toLowerCase())) return;
                scriptList.getItems().add(script);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        if (scriptList.getItems().isEmpty()) {
            scriptTitle.setText("Please Select a Script");
            scriptDescription.setText("Create one in the scripts folder: AppData/Roaming/PyTools/Scripts.\n(You can open it with the folder button on the sidebar)\n\nBEWARE: This may also be visible due to a bad search!");
            inputArea.getChildren().clear();
            outputArea.clear();
            codeArea.clear();
            runButton.setDisable(true);
        } else {
            scriptList.getSelectionModel().selectFirst();
            runButton.setDisable(false);
        }
    }
    public void reloadScriptsList() {
        reloadScriptsList("");
    }

    public void runScript() {
        this.inputList.forEach((input) -> {
            System.out.println(input.getValue().toString());
        });
        List<String> lines = scriptList.getSelectionModel().getSelectedItem().getLines();
        List<String> output = PyUtil.executePythonCmd(lines.toArray(new String[lines.size()]));
        output.forEach((cLine) -> {
            System.out.println(cLine);
        });
    }

    public void openScriptsFolder() {
        try {
            Desktop.getDesktop().open(DataUtil.SCRIPTS_DIR.toFile());
        } catch (IOException ignored) {}
    }
}