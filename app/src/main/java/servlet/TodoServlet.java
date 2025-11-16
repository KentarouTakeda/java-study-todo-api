package servlet;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;
import model.TodoModel;
import repository.TodoRepository;

@WebServlet("/todos/*")
public class TodoServlet extends HttpServlet {
    private TodoRepository todoRepository = new TodoRepository();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json; charset=UTF-8");

        var pathParts = this.parsePathInfo(request);

        if (pathParts.length == 0) {
            this.handleIndex(request, response);

            return;
        }

        if (pathParts.length == 1) {
            this.handleFind(request, response, pathParts[0]);

            return;
        }

        this.sendError(response, 404, "not found");
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json; charset=UTF-8");

        var pathParts = this.parsePathInfo(request);

        if (pathParts.length == 1) {
            this.handleDestroy(request, response, pathParts[0]);

            return;
        }

        this.sendError(response, 404, "not found");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json; charset=UTF-8");

        var pathParts = this.parsePathInfo(request);

        if (pathParts.length == 0) {
            this.handleCreate(request, response);

            return;
        }

        this.sendError(response, 404, "not found");
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json; charset=UTF-8");

        var pathParts = this.parsePathInfo(request);

        if (pathParts.length == 1) {
            this.handleUpdate(request, response, pathParts[0]);

            return;
        }

        this.sendError(response, 404, "not found");
    }

    private void handleIndex(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        var json = this.json(todoRepository.findAll());

        response.getWriter().println(json);
    }

    private void handleCreate(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        var title = request.getParameter("title");

        if (title == null || title.isEmpty()) {
            this.sendError(response, 400, "title is required");

            return;
        }

        var todo = new TodoModel(title);

        todoRepository.create(todo);

        response.setStatus(HttpServletResponse.SC_CREATED);
        response.getWriter().println(this.json(todo));
    }

    private void handleFind(HttpServletRequest request, HttpServletResponse response, String id)
            throws ServletException, IOException {
        try {
            var todo = todoRepository.find(id);

            response.getWriter().println(this.json(todo));
        } catch (repository.ModelNotFoundException e) {
            this.sendError(response, 404, "not found");
        }
    }

    private void handleDestroy(HttpServletRequest request, HttpServletResponse response, String id)
            throws ServletException, IOException {
        try {
            var todo = todoRepository.delete(id);

            response.getWriter().println(this.json(todo));
        } catch (repository.ModelNotFoundException e) {
            this.sendError(response, 404, "not found");
        }
    }

    private void handleUpdate(HttpServletRequest request, HttpServletResponse response, String id)
            throws ServletException, IOException {
        try {
            var todo = todoRepository.find(id).setCompleted();

            todoRepository.update(todo);

            response.getWriter().println(this.json(todo));
        } catch (repository.ModelNotFoundException e) {
            this.sendError(response, 404, "not found");
        }
    }

    private void sendError(HttpServletResponse response, int status, String title)
            throws IOException {
        response.setStatus(status);

        var error =
                Map.of(
                        "status", status,
                        "title", title);

        var json = this.json(error);

        response.getWriter().println(json);
    }

    private String json(Object object) throws JsonProcessingException {
        return new ObjectMapper().writeValueAsString(object);
    }

    private String[] parsePathInfo(HttpServletRequest request) {
        var pathInfo = request.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            return new String[0];
        }

        return pathInfo.substring(1).split("/");
    }
}
