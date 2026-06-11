package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;

public class Controller {

    @FXML
    private Label lblK;

    @FXML
    private Label lblResult;

    @FXML
    private Slider sliderK;

    private long k = 1;

    @FXML
    void initialize() {
        sliderK.valueProperty().addListener((observable, oldValue, newValue) -> {
            k = Math.round(newValue.doubleValue());

            if (k < 1) {
                k = 1;
            }

            if (k > 20) {
                k = 20;
            }

            lblK.setText(String.valueOf(k));
            lblResult.setText("k-ийн утга сонгогдлоо.");
        });
    }

    @FXML
    void onCalculateClick() {
        long answer = (k + 3) * (k + 2) * (k + 1) / 6;

        lblResult.setText(k + " шагайны ялгаатай буултын тоо = " + answer);
    }
}