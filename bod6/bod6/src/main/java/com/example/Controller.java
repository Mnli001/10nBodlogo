package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private Label intSum;

    @FXML
    private TextField intnNumber;

    @FXML
    void onCalculateClick(ActionEvent event) {
        int n = Integer.parseInt(intnNumber.getText());
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        intSum.setText(String.valueOf(sum));

    }

}
