package com.example.finalproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HomeController extends BaseController {
    @FXML
    private Label statusLabel;
    @Override
    protected void onVTSClientSet() {
        System.out.println("HomeController: VTSClient を受け取りました！");
        if (statusLabel != null && this.vtsClient != null) {
            statusLabel.setText("VTS接続済み");
        }
    }
    @FXML
    private void onBackClick(ActionEvent event) {
        SceneManager.backToPrevious(event, this.vtsClient);
    }
    @FXML
    private void onClothesClick(ActionEvent event) {
        SceneManager.switchScene(event, SceneManager.AppScene.CLOTHING_ACCESSORY, this.vtsClient);
    }
    @FXML
    private void onEmotionClick(ActionEvent event) {
        SceneManager.switchScene(event, SceneManager.AppScene.EXPRESSION, this.vtsClient);
    }
}