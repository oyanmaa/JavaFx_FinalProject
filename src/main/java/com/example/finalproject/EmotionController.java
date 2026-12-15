package com.example.finalproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class EmotionController extends BaseController {

    @FXML
    private Label statusLabel;

    @FXML
    private Label userName;

    @FXML
    private ToggleGroup emotion;

    @Override
    protected void onVTSClientSet() {
        System.out.println("EmotionController: VTSClient を受け取りました！");
        if (statusLabel != null) {
            if (this.vtsClient != null && this.vtsClient.isOpen()) {
                statusLabel.setText("VTS接続済み");
            } else {
                statusLabel.setText("VTS未接続");
            }
        }
        if (emotion != null && emotion.getSelectedToggle() instanceof RadioButton selectedRb) {
            applyExpression(selectedRb, true);
        }
    }

    @FXML
    private void onBackClick(ActionEvent event) {
        SceneManager.backToPrevious(event, this.vtsClient);
    }

    @FXML
    public void initialize() {
        if (emotion == null) {
            System.err.println("警告: ToggleGroup (fx:id=\"emotion\") が見つかりません");
            return;
        }

        // ラジオボタンの選択が切り替わった瞬間に自動実行
        emotion.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            // 前に選ばれていた表情を OFF にする
            if (oldToggle instanceof RadioButton oldRb) {
                applyExpression(oldRb, false);
            }
            // 新しく選ばれた表情を ON にする
            if (newToggle instanceof RadioButton newRb) {
                applyExpression(newRb, true);
            }
        });
    }

    private void applyExpression(RadioButton rb, boolean active) {
        if (this.vtsClient == null || !this.vtsClient.isOpen()) {
            System.err.println("VTS未接続のため送信できません");
            return;
        }
        Object data = rb.getUserData();
        if (data != null && !data.toString().isBlank()) {
            String expressionFile = data.toString().trim();
            this.vtsClient.setExpressionActive(expressionFile, active);
        }
    }
}