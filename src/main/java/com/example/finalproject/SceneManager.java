package com.example.finalproject;

import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

public class SceneManager {

    public enum AppScene {
        LOGIN("login-view.fxml", "VTS Controller - ログイン"),
        HOME("home-view.fxml", "VTS Controller - ホーム"),
        CLOTHING_ACCESSORY("clothes_accessories-view.fxml", "VTS Controller - アクセサリー&服"),
        EXPRESSION("emotions-view.fxml", "VTS Controller - 表情");

        private final String fxmlName;
        private final String title;

        AppScene(String fxmlName, String title) {
            this.fxmlName = fxmlName;
            this.title = title;
        }

        public String getFxmlName() { return fxmlName; }
        public String getTitle() { return title; }

        public static AppScene fromFxmlName(String fxmlName) {
            for (AppScene scene : values()) {
                if (scene.getFxmlName().equalsIgnoreCase(fxmlName)) {
                    return scene;
                }
            }
            return null;
        }
    }

    private static final Deque<AppScene> historyStack = new ArrayDeque<>();
    private static AppScene currentScene = AppScene.LOGIN;

        public static void switchScene(Event event, AppScene targetScene, VTSClient client) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        switchSceneWithStage(stage, targetScene, client);
    }

    public static void switchSceneWithStage(Stage stage, AppScene targetScene, VTSClient client) {
        if (targetScene == null || stage == null) return;

        if (currentScene != targetScene) {
            if (targetScene == AppScene.LOGIN) {
                historyStack.clear();
            } else {
                historyStack.push(currentScene);
            }
        }

        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(targetScene.getFxmlName()));
            Parent root = loader.load();

            Object controller = loader.getController();
            if (controller instanceof BaseController baseController) {
                baseController.setVtsClient(client);
            }

            stage.setScene(new Scene(root));
            stage.setTitle(targetScene.getTitle());
            stage.show();

            currentScene = targetScene;
            System.out.println("画面切り替え完了: " + targetScene.name());

        } catch (IOException e) {
            System.err.println("画面ロード失敗: " + targetScene.getFxmlName());
            e.printStackTrace();
        }
    }

    public static void backToPrevious(Event event, VTSClient client) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        AppScene prev = historyStack.isEmpty() ? AppScene.HOME : historyStack.pop();
        switchSceneWithStage(stage, prev, client);
    }

    public static void backToHome(Event event, VTSClient client) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        historyStack.clear();
        switchSceneWithStage(stage, AppScene.HOME, client);
    }

    public static void switchSceneByFxml(Event event, String fxmlName, VTSClient client) {
        AppScene appScene = AppScene.fromFxmlName(fxmlName);
        if (appScene != null) {
            switchScene(event, appScene, client);
        }
    }
}