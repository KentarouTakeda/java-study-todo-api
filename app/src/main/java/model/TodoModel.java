package model;

import java.util.UUID;

public final class TodoModel implements Model {
    public final String id;

    public final String title;

    public final boolean isCompleted;

    public TodoModel(String title) {
        this.id = UUID.randomUUID().toString();

        this.title = title;

        this.isCompleted = false;
    }

    private TodoModel(String id, String title, boolean isCompleted) {
        this.id = id;

        this.title = title;

        this.isCompleted = isCompleted;
    }

    public TodoModel setCompleted() {
        return new TodoModel(id, this.title, true);
    }
}
