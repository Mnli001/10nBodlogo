package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField txtA;

    @FXML
    private TextField txtB;

    @FXML
    private TextField txtC;

    @FXML
    private Label lblResult;

    @FXML
    void onCalculateClick(ActionEvent event) {
        try {
            double s1 = Double.parseDouble(txtA.getText());
            double s2 = Double.parseDouble(txtB.getText());
            double s3 = Double.parseDouble(txtC.getText());

            double a = Math.sqrt(s1 * s3 / s2);
            double b = Math.sqrt(s1 * s2 / s3);
            double c = Math.sqrt(s2 * s3 / s1);

            double result = 4 * (a + b + c);

            lblResult.setText(String.format("%.2f", result));

        } catch (Exception e) {
            lblResult.setText("Алдаа");
        }
    }
}