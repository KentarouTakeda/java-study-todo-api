package repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.TodoModel;

public final class TodoRepository {
    private final List<TodoModel> todos = Collections.synchronizedList(new ArrayList<>());

    public List<TodoModel> findAll() {
        return List.copyOf(todos);
    }

    public TodoModel find(String id) throws ModelNotFoundException {
        TodoModel todo = todos.stream().filter(t -> t.id.equals(id)).findFirst().orElse(null);

        if (todo == null) {
            throw new ModelNotFoundException(TodoModel.class);
        }

        return todo;
    }

    public void create(TodoModel todoModel) {
        todos.add(todoModel);
    }

    public TodoModel delete(String id) throws ModelNotFoundException {
        synchronized (todos) {
            TodoModel todo = find(id);

            todos.remove(todo);

            return todo;
        }
    }

    public void update(TodoModel todo) {
        synchronized (todos) {
            for (int i = 0; i < todos.size(); i++) {
                if (!todos.get(i).id.equals(todo.id)) {
                    continue;
                }

                todos.set(i, todo);
                break;
            }
        }
    }
}
