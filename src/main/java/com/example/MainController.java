package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class MainController {
    
    @FXML
    private Label welcomeLabel;
    
    @FXML
    private Button clickButton;
    
    private int clickCount = 0;
    
    @FXML
    private void initialize() {
        welcomeLabel.setText("Welcome to JavaFX!");
        clickButton.setOnAction(e -> handleButtonClick());
    }
    
    private void handleButtonClick() {
        clickCount++;
        welcomeLabel.setText("Button clicked " + clickCount + " time(s)!");
    }
}
