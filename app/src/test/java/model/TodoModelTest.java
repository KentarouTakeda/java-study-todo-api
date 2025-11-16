package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class TodoModelTest {
    @Test
    void Todoモデルの作成() {
        TodoModel todo = new TodoModel("foo");

        //

        assertEquals("foo", todo.title);
        assertFalse(todo.isCompleted);
    }

    @Test
    void 作成したTodoを完了済にする() {
        TodoModel todo = new TodoModel("foo");

        TodoModel completedTodo = todo.setCompleted();

        //

        assertNotSame(todo, completedTodo);
        assertTrue(completedTodo.isCompleted);
    }
}
