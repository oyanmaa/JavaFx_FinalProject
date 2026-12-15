package com.example.finalproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.ToggleGroup;
import org.controlsfx.control.ToggleSwitch;

import java.util.List;

public class Clothes_AccessoriesController extends BaseController {

    @FXML
    private Label statusLabel;
    @FXML
    private ToggleSwitch hornSwitch;
    @FXML
    private ToggleSwitch sleeveSwitch;
    @FXML
    private ToggleSwitch chokerSwitch;
    @FXML
    private ToggleSwitch ribbonSwitch;
    @FXML
    private ToggleSwitch headDressSwitch;
    @FXML
    private Label userName;

    @FXML
    private ToggleGroup emotion;

    @Override
    protected void onVTSClientSet() {
        if (statusLabel != null) {
            if (this.vtsClient != null && this.vtsClient.isOpen()) {
                statusLabel.setText("VTS接続済み");
            } else {
                statusLabel.setText("VTS未接続");
            }
        }
    }

    @FXML
    public void initialize() {
        List<ToggleSwitch> switches = List.of(
                hornSwitch,
                sleeveSwitch,
                chokerSwitch,
                ribbonSwitch,
                headDressSwitch
        );

        for (ToggleSwitch sw : switches) {
            if (sw == null) continue;

            sw.selectedProperty().addListener((obs, oldVal, isNowOn) -> {
                if (this.vtsClient == null || !this.vtsClient.isOpen()) {
                    System.err.println("VTS未接続のため送信できません");
                    return;
                }

                Object data = sw.getUserData();
                if (data != null && !data.toString().isBlank()) {
                    String fileName = data.toString().trim();
                    this.vtsClient.setExpressionActive(fileName, isNowOn);
                } else {
                    System.err.println("警告: " + sw.getId() + " に userData が設定されていません");
                }
            });
        }
    }

    @FXML
    private void onBackClick(ActionEvent event) {
        SceneManager.backToPrevious(event, this.vtsClient);
    }
}