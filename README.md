# JavaFX アプリ開発
### プロジェクト名：FinalProject
## 必須仕様と使用場所
- 画面遷移 → 管理画面を切り替えることで実装
- AddListener → EmotionController、Clothes_AccessoriesControllerのトグルスイッチで実装
- データ取得 → VtubeStadioと接続
- レスポンスの解析 → VtubeStadioからデータの情報を引っ張ってくる(アクセサリー、服のon、off)
- 画面表示 → モデルの名前の表示
- エラーハンドリング → 画面の右上に通信状況を表示
- Dialog → ログアウト時に確認画面を表示
## 実行条件
本アプリはsteamでのVtubeStadioがダウンロードされているのが条件となります。
## 概要
steam版のVtube StadioをJavaFX側で操作、管理できるようにする。
## 🛠開発環境・技術スタック
| 分類 | 技術 / ツール | バージョン |
| :--- | :--- | :--- |
| **言語** | Java | 25 |
| **ビルドツール** | Apache Maven | - |
| **GUI フレームワーク** | JavaFX | 17.0.6 |
| **UI 拡張ライブラリ** | ControlsFX | 11.2.1 |
| **テストフレームワーク** | JUnit | 5.10.2 |
## 手順
1. steam版のVtube Stadioのapiを利用する
2. JavaFX側のGUIでVtube Stadioを操作する
3. JavaFX側での操作をVtube Stadioに反映させる
## 機能
#### 対応しているVtuberのモデルの衣装や表情をJavaFX側で操作できる
- モデルの衣装を着脱できる
- モデルの表情をチェンジできる
- モデルの小物(アクセサリーの着脱ができる)
## 検証
Vtube StadioとJavaFXの両方を立ち上げて確認する
## 外部リンク
[Vtube Stadioとは](https://denchisoft.com/)
## ディレクトリ構成 (Directory Structure)

```text
FinalProject/
├── pom.xml                                        # Maven依存関係設定 (JavaFX, ControlsFX, WebSocket, Gson)
├── README.md                                      # プロジェクトドキュメント
└── src/
    └── main/
        ├── java/
        │   └── com/example/finalproject/          # Javaソースコード
        │       ├── HelloApplication.java          # アプリ起動エントリポイント (Main)
        │       ├── VTSClient.java                 # VTube StudioとのWebSocket通信・認証・API送信
        │       ├── SceneManager.java              # 画面遷移・履歴管理（戻るボタン対応）
        │       ├── BaseController.java            # 全画面共通の親コントローラー（VTSClient受け渡し）
        │       │
        │       ├── LoginController.java           # ログイン・VTS接続画面の制御
        │       ├── HomeController.java            # メインホーム画面（ナビゲーションメニュー）の制御
        │       ├── EmotionController.java         # 表情切り替えページ（ラジオボタン排他制御）
        │       └── Clothes_AccessoriesController.java          # 衣装＆アクセサリー統合ページ（トグルスイッチ制御）
        │
        └── resources/
            └── com/example/finalproject/          # FXMLレイアウト・画像リソース
                ├── login-view.fxml                # ログイン画面レイアウト
                ├── home-view.fxml                 # ホーム画面レイアウト
                ├── expression-view.fxml           # 表情切り替え画面レイアウト
                ├── outfit-view.fxml               # 衣装＆アクセサリー統合画面レイアウト
                │
                └── img/                           # 静的画像リソース
                    └── icon.png                   # アプリアイコン
```
