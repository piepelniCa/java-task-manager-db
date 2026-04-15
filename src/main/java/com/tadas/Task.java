package com.tadas;

public class Task {
    int id;
    String title;
    boolean done;

    public Task(int id, String title, boolean done) {
        this.id = id;
        this.title = title;
        this.done = done;
    }

    public Task(String title) {
        this.title = title;
        this.done = false;
    }
}