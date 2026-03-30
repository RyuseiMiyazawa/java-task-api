package com.example.taskapi;

import java.util.List;

public final class TaskApi {
    private TaskApi() {
    }

    public static String health() {
        return "ok";
    }

    public static String tasksJson() {
        List<Task> tasks = List.of(
            new Task(1, "write docs", false),
            new Task(2, "review API", true)
        );

        return "[{\"id\":1,\"title\":\"write docs\",\"done\":false},{\"id\":2,\"title\":\"review API\",\"done\":true}]";
    }
}
