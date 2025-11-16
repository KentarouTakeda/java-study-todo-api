package repository;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import model.TodoModel;
import org.junit.jupiter.api.Test;

public class TodoRepositoryTest {
    @Test
    void Todoの新規保存() {
        TodoRepository todoRepository = new TodoRepository();

        TodoModel todoModel = new TodoModel("foo");

        //

        todoRepository.create(todoModel);

        //

        assertSame(1, todoRepository.findAll().size());
    }

    @Test
    void Todoの全件取得() {
        TodoRepository todoRepository = new TodoRepository();

        TodoModel todoModel1 = new TodoModel("foo");
        TodoModel todoModel2 = new TodoModel("bar");

        //

        todoRepository.create(todoModel1);
        todoRepository.create(todoModel2);

        //

        assertSame(2, todoRepository.findAll().size());
        assertSame("foo", todoRepository.findAll().get(0).title);
        assertSame("bar", todoRepository.findAll().get(1).title);
    }

    @Test
    void Todoの1件取得_成功() throws ModelNotFoundException {
        TodoRepository todoRepository = new TodoRepository();

        TodoModel todoModel1 = new TodoModel("foo");
        TodoModel todoModel2 = new TodoModel("bar");
        TodoModel todoModel3 = new TodoModel("baz");

        //

        todoRepository.create(todoModel1);
        todoRepository.create(todoModel2);
        todoRepository.create(todoModel3);

        //

        assertSame("bar", todoRepository.find(todoModel2.id).title);
    }

    @Test
    void Todoの1件取得_失敗() {
        TodoRepository todoRepository = new TodoRepository();

        //

        assertThrows(ModelNotFoundException.class, () -> todoRepository.find("hoge"));
    }

    @Test
    void Todoの削除_成功() throws ModelNotFoundException {
        TodoRepository todoRepository = new TodoRepository();

        TodoModel todoModel1 = new TodoModel("foo");
        TodoModel todoModel2 = new TodoModel("bar");

        todoRepository.create(todoModel1);
        todoRepository.create(todoModel2);

        TodoModel todo = todoRepository.delete(todoModel1.id);

        assertSame("foo", todo.title);
        assertSame(todoModel1.id, todo.id);
        assertSame(1, todoRepository.findAll().size());
        assertSame("bar", todoRepository.findAll().get(0).title);
    }

    @Test
    void Todoの削除_失敗() {
        TodoRepository todoRepository = new TodoRepository();

        assertThrows(ModelNotFoundException.class, () -> todoRepository.delete("non-existent-id"));
    }
}
