package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class Controller {

    @FXML
    private Label lblN;

    @FXML
    private Label lblResult;

    private long n = 1;

    private void updateN() {
        lblN.setText(String.valueOf(n));
    }

    @FXML
    void onMinusTenClick(ActionEvent event) {
        n -= 10;

        if (n < 1) {
            n = 1;
        }

        updateN();
    }

    @FXML
    void onMinusOneClick(ActionEvent event) {
        n--;

        if (n < 1) {
            n = 1;
        }

        updateN();
    }

    @FXML
    void onPlusOneClick(ActionEvent event) {
        n++;
        updateN();
    }

    @FXML
    void onPlusTenClick(ActionEvent event) {
        n += 10;
        updateN();
    }

    @FXML
    void onClearClick(ActionEvent event) {
        n = 1;
        updateN();
        lblResult.setText("Цэвэрлэгдлээ. n = 1 боллоо.");
    }

    @FXML
    void onCalculateClick(ActionEvent event) {
        long sum = n * (n + 1) / 2;

        lblResult.setText("1-ээс " + n + " хүртэлх нийлбэр = " + sum);
    }
}