package com.algorithms.friend.task;

public class Task {
    private String id;
    private String description;
    private String priority;

    public Task(String id, String description, String priority) {
        this.id = id;
        this.description = description;
        this.priority = priority;
    }

    public String getId() { return id; }
    public String getDescription() { return description; }
    public String getPriority() { return priority; }

    @Override
    public String toString() {
        return "Task [ID=" + id + ", Desc=" + description + ", Priority=" + priority + "]";
    }
}
