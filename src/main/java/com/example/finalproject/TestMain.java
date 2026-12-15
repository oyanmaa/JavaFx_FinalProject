package com.example.finalproject;

import java.net.URI;

public class TestMain {
    public static void main(String[] args) {
        try {
            URI uri = new URI("ws://localhost:8001");
            VTSClient client = new VTSClient(uri);

            System.out.println("VTSへ接続を開始します...");
            client.connect();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}