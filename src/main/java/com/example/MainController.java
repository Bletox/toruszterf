package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;

public class MainController {

    @FXML
    private TextField distanceFiled;

    @FXML
    private TextField radiusField;

    @FXML
    private TextField volumeField;

    @FXML
    void onClickClardButton(ActionEvent event) {

    }

    void startClard() {
        String radiusStr = radiusField.getText();
        double radius = Double.parseDouble(radiusStr);

        String distanceStr = distanceFiled.getText();
        double distance = Double.parseDouble(distanceStr);

        double volume = 0;
        volumeField.setText(String.valueOf(volume));
    }

}
