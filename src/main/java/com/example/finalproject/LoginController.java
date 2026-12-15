package com.example.finalproject;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.net.URI;

public class LoginController extends BaseController {

    @FXML
    private Label statusLabel;

    @FXML
    public void onLoginClick(ActionEvent event) {
        if (statusLabel != null) {
            statusLabel.setText("VTube Studio に接続中...");
        }

        Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        try {
            URI uri = new URI("ws://localhost:8001");

            this.vtsClient = new VTSClient(uri) {
                @Override
                public void onMessage(String message) {
                    super.onMessage(message);

                    try {
                        JsonObject json = JsonParser.parseString(message).getAsJsonObject();
                        String messageType = json.get("messageType").getAsString();

                        if ("AuthenticationResponse".equals(messageType)) {
                            boolean isAuth = json.getAsJsonObject("data").get("authenticated").getAsBoolean();
                            if (isAuth) {
                                Platform.runLater(() -> {
                                    SceneManager.switchSceneWithStage(currentStage, SceneManager.AppScene.HOME, this);
                                });
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override
                public void onError(Exception ex) {
                    ex.printStackTrace();
                    Platform.runLater(() -> {
                        if (statusLabel != null) {
                            statusLabel.setText("接続エラー: VTSが起動しているか確認してください");
                        }
                    });
                }
            };

            this.vtsClient.connect();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}