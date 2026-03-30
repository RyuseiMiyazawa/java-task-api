package com.example.taskapi;

public final class TaskApiTest {
    public static void main(String[] args) {
        assertEquals("ok", TaskApi.health(), "health");
        if (!TaskApi.tasksJson().contains("\"title\":\"write docs\"")) {
            throw new AssertionError("tasks json does not contain expected task");
        }
        System.out.println("OK");
    }

    private static void assertEquals(String expected, String actual, String label) {
        if (!expected.equals(actual)) {
            throw new AssertionError(label + ": expected=" + expected + ", actual=" + actual);
        }
    }
}
