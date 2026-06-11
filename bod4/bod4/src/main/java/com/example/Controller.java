package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField intA;

    @FXML
    private TextField intB;

    @FXML
    private Label intHighNumber;

    @FXML
    void onCalculateClick(ActionEvent event) {
        try {
            int a = Integer.parseInt(intA.getText());
            int b = Integer.parseInt(intB.getText());

            if (a > b) {
                intHighNumber.setText(String.valueOf(a));
            } else if (b > a) {
                intHighNumber.setText(String.valueOf(b));
            } else if (a == b) {
                intHighNumber.setText("Тэнцүү");
            }

        } catch (NumberFormatException e) {
            intHighNumber.setText("Зөв тоо оруул");
        }
    }
}