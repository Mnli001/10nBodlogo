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
            double a = Double.parseDouble(txtA.getText().trim());
            double b = Double.parseDouble(txtB.getText().trim());
            double c = Double.parseDouble(txtC.getText().trim());

            if (a <= 0 || b <= 0 || c <= 0) {
                lblResult.setText("Тал 0-ээс их байх ёстой");
                return;
            }

            if (a + b <= c || a + c <= b || b + c <= a) {
                lblResult.setText("Гурвалжин үүсэхгүй");
                return;
            }

            double p = (a + b + c) / 2;

            double area = Math.sqrt(p * (p - a) * (p - b) * (p - c));

            lblResult.setText(String.format("%.2f", area));

        } catch (NumberFormatException e) {
            lblResult.setText("Зөв тоо оруулна уу");
        }
    }
}