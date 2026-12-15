package com.example.finalproject;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

import java.net.URI;

public class VTSClient extends WebSocketClient {

    private String authenticationToken = null;

    public VTSClient(URI serverUri) {
        super(serverUri);
    }

    @Override
    public void onOpen(ServerHandshake handshakedata) {
        System.out.println("VTSへのWebSocket接続が開きました！");
        requestAuthenticationToken();
    }

    @Override
    public void onMessage(String message) {
        System.out.println("VTSからの受信データ: " + message);

        JsonObject json = JsonParser.parseString(message).getAsJsonObject();
        String messageType = json.get("messageType").getAsString();

        if ("AuthenticationTokenResponse".equals(messageType)) {
            JsonObject data = json.getAsJsonObject("data");
            this.authenticationToken = data.get("authenticationToken").getAsString();
            System.out.println("★ 認証トークンを取得しました！: " + this.authenticationToken);
            authenticate();
        } else if ("AuthenticationResponse".equals(messageType)) {
            JsonObject data = json.getAsJsonObject("data");
            boolean authenticated = data.get("authenticated").getAsBoolean();
            if (authenticated) {
                System.out.println("★ VTSログイン（認証）に成功しました！これで準備完了です！");
            }
        }
            if ("CurrentModelResponse".equals(messageType)) {
                JsonObject data = json.getAsJsonObject("data");
                if (data.get("modelLoaded").getAsBoolean()) {
                    String modelName = data.get("modelName").getAsString();
                    System.out.println("現在読み込まれているモデル: " + modelName);
                }
            }
    }

    @Override
    public void onClose(int code, String reason, boolean remote) {
        System.out.println("VTSとの接続が閉じられました: " + reason);
    }

    @Override
    public void onError(Exception ex) {
        System.err.println("エラーが発生しました: " + ex.getMessage());
    }

    public void requestAuthenticationToken() {
        JsonObject request = new JsonObject();
        request.addProperty("apiName", "VTubeStudioPublicAPI");
        request.addProperty("apiVersion", "1.0");
        request.addProperty("requestID", "TokenReq");
        request.addProperty("messageType", "AuthenticationTokenRequest");

        JsonObject data = new JsonObject();
        data.addProperty("pluginName", "MyJavaFXController");
        data.addProperty("pluginDeveloper", "DeveloperName");
        request.add("data", data);

        send(request.toString());
        System.out.println("VTSへ認証リクエストを送信しました。VTS画面を確認してください！");
    }

    private void authenticate() {
        JsonObject request = new JsonObject();
        request.addProperty("apiName", "VTubeStudioPublicAPI");
        request.addProperty("apiVersion", "1.0");
        request.addProperty("requestID", "AuthReq");
        request.addProperty("messageType", "AuthenticationRequest");

        JsonObject data = new JsonObject();
        data.addProperty("pluginName", "MyJavaFXController");
        data.addProperty("pluginDeveloper", "DeveloperName");
        data.addProperty("authenticationToken", this.authenticationToken);
        request.add("data", data);

        send(request.toString());
    }

    public String getAuthenticationToken() {
        return authenticationToken;
    }

    public void setExpressionActive(String expressionFile, boolean active) {
        if (this.isOpen()) {
            String json = String.format("""
                {
                    "apiName": "VTubeStudioPublicAPI",
                    "apiVersion": "1.0",
                    "requestID": "SetExpressionReq",
                    "messageType": "ExpressionActivationRequest",
                    "data": {
                        "expressionFile": "%s",
                        "active": %b
                    }
                }
                """, expressionFile, active);
            this.send(json);
            System.out.println("表情切替送信: " + expressionFile + " -> " + (active ? "ON" : "OFF"));
        }
    }
}