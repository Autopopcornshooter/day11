package EST.day11.controller;

import EST.day11.domain.Todo;
import EST.day11.dto.RequestTodo;
import EST.day11.dto.ResponseTodo;
import EST.day11.service.TodoService;
import lombok.AllArgsConstructor;
import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@AllArgsConstructor
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService todoService;

    @GetMapping()
    public ResponseEntity<List<ResponseTodo>> findAll(){

        return ResponseEntity.status(HttpStatus.OK).body(todoService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<ResponseTodo> findById(@PathVariable Long id){
        ResponseTodo response=todoService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @PostMapping
    public ResponseEntity<List<Todo>> addTodo(@RequestBody List<RequestTodo> requestList){
        List<Todo> list = requestList.stream()
                .map(todoService::save)
                .toList();
        return ResponseEntity.status(HttpStatus.OK).body(list);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Todo> update(@PathVariable Long id, @RequestBody RequestTodo request){
        Todo todo=todoService.updateTodo(id,request);
        return ResponseEntity.status(HttpStatus.OK).body(todo);
    }
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        todoService.deleteById(id);
    }
}
