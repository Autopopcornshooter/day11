package EST.day11.service;

import EST.day11.domain.Todo;
import EST.day11.dto.RequestTodo;
import EST.day11.dto.ResponseTodo;
import EST.day11.errorController.CustomException;
import EST.day11.errorController.ErrorCode;
import EST.day11.repository.TodoRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.apache.catalina.connector.Response;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TodoService {
    private final TodoRepository todoRepository;

    public Todo save(RequestTodo request) {
        return todoRepository.save(request.toEntity());
    }

    public List<ResponseTodo> findAll() {
        return todoRepository.findAll()
                .stream()
                .map(entity -> new ResponseTodo(entity.getId(), entity.getTitle(), entity.isCompleted()))
                .toList();
    }

    public void deleteById(Long id) {
        todoRepository.deleteById(id);
    }

    public ResponseTodo findById(Long id) {
        Todo todo = todoRepository.findById(id).orElseThrow(() -> new CustomException(ErrorCode.TODO_NOT_FOUND));
        return new ResponseTodo(todo.getId(), todo.getTitle(), todo.isCompleted());
    }

    @Transactional
    public Todo updateTodo(Long id, RequestTodo request) {
        Todo todo = todoRepository.findById(id).orElseThrow(() -> new CustomException(ErrorCode.TODO_NOT_FOUND));
        todo.update(request.getTitle(), request.isCompleted());     //Transactional 어노테이션으로 인해 todoRepository에 자동 세이브?
        return todo;
    }


}
