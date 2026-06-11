package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField intNumber;

    @FXML
    private Label txtYesOrNo;

    @FXML
    void onCalculateClick(ActionEvent event) {
        int number = Integer.parseInt(intNumber.getText());
        if (number < 10) {
            txtYesOrNo.setText("NO");
        } else {
            txtYesOrNo.setText("YES");
        }

    }

}
