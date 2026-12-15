package com.example.finalproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;

public abstract class BaseController {

    protected VTSClient vtsClient;

    public void setVtsClient(VTSClient client) {
        this.vtsClient = client;
        onVTSClientSet();
    }

    protected void onVTSClientSet() {
    }
}