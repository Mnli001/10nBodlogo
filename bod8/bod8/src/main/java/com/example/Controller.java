package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField txtLetter;

    @FXML
    private Label lblResult;

    @FXML
    void onConvertClick(ActionEvent event) {
        String input = txtLetter.getText().trim();

        char ch = input.charAt(0);

        if (ch < 'a' || ch > 'z') {
            lblResult.setText("a-z жижиг үсэг оруул");
            return;
        }

        char upper = Character.toUpperCase(ch);

        lblResult.setText(String.valueOf(upper));
    }
}