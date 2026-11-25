package cl.duoc.colegio.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class CursoController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
