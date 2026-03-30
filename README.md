# java-task-api

メモリ上のタスク一覧を返すシンプルな Java HTTP API です。

## 実行

```bash
javac -d out src/main/java/com/example/taskapi/*.java src/test/java/com/example/taskapi/*.java
java -cp out com.example.taskapi.Main
```

## エンドポイント

- `GET /health`
- `GET /tasks`

## テスト

```bash
javac -d out src/main/java/com/example/taskapi/*.java src/test/java/com/example/taskapi/*.java
java -cp out com.example.taskapi.TaskApiTest
```
