package EST.day11.controller;

import EST.day11.domain.Todo;
import EST.day11.dto.RequestTodo;
import EST.day11.errorController.CustomException;
import EST.day11.errorController.ErrorCode;
import EST.day11.repository.TodoRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MockMvcBuilder;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import javax.xml.transform.Result;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TodoControllerTest {
    @Getter
    @AllArgsConstructor
    public enum TestCase{
        ADD_TEST_CASE("/api/todos","test title",false),
        UPDATE_Test_CASE("/api/todos/1","modified test title",true),
        DELETE_TEST_CASE("/api/todos/1","test title",false),
        FIND_ALL_TEST_CASE("/api/todos","test title",false),
        FIND_TEST_CASE("/api/todos/1","test title",false);
        private final String url;
        private final String title;
        private final boolean completed;
    }
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private WebApplicationContext webApplicationContext;
    @Autowired
    private TodoRepository todoRepository;

    @BeforeEach
    public void mockMvcSetup(){
        this.mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        todoRepository.deleteAll();
    }
    @DisplayName("Todo 추가 성공")
    @Test
    public void addTodoTest() throws Exception{
        String url=TestCase.ADD_TEST_CASE.getUrl();
        String title=TestCase.ADD_TEST_CASE.getTitle();
        boolean completed=TestCase.ADD_TEST_CASE.isCompleted();

        RequestTodo request=new RequestTodo(title, completed);

        String requestBody=objectMapper.writeValueAsString(request);

        ResultActions result= mockMvc.perform(post(url)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(requestBody));

        result.andExpect(status().isCreated());

        List<Todo> todoList=todoRepository.findAll();

        assertThat(todoList.size()).isEqualTo(1);
        assertThat(todoList.get(0).getTitle()).isEqualTo(title);
        assertThat(todoList.get(0).isCompleted()).isEqualTo(completed);
    }
    @DisplayName("Todo 전체 리스트 조회 성공")
    @Test
    public void findAllTest() throws Exception{
        String url=TestCase.FIND_ALL_TEST_CASE.getUrl();
        String title=TestCase.FIND_ALL_TEST_CASE.getTitle();
        boolean completed=TestCase.FIND_ALL_TEST_CASE.isCompleted();
        Todo todo=Todo.builder()
                .title(title)
                .completed(completed)
                .build();

        todoRepository.save(todo);

        ResultActions result=mockMvc.perform(get(url));

        result.andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value(todo.getTitle()))
                .andExpect(jsonPath("$[0].completed").value(todo.isCompleted()));
    }
    @DisplayName("Todo 단 건 조회 성공")
    @Test
    public void findById() throws Exception{
        String url=TestCase.FIND_TEST_CASE.getUrl();
        String title=TestCase.FIND_TEST_CASE.getTitle();
        boolean completed=TestCase.FIND_TEST_CASE.isCompleted();
        Todo todo=Todo.builder()
                .title(title)
                .completed(completed)
                .build();

        todoRepository.save(todo);

        ResultActions result=mockMvc.perform(get(url,todo.getId()));

        result.andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(todo.getId()))
                .andExpect(jsonPath("$.title").value(todo.getTitle()))
                .andExpect(jsonPath("$.completed").value(todo.isCompleted()));
    }
    @DisplayName("Todo 삭제 성공")
    @Test
    public void deleteById() throws Exception{
        String url=TestCase.DELETE_TEST_CASE.getUrl();
        String title=TestCase.DELETE_TEST_CASE.getTitle();
        boolean completed=TestCase.DELETE_TEST_CASE.isCompleted();
        Todo todo=todoRepository.save(new Todo(title,completed));
        Long id=todo.getId();

        ResultActions result=mockMvc.perform(delete(url,id)).andExpect(status().isOk());

        List<Todo> list=todoRepository.findAll();
        assertThat(list).isEmpty();


    }
    @DisplayName("Todo 수정 성공")
    @Test
    public void updateTest() throws Exception{
        String url=TestCase.ADD_TEST_CASE.getUrl();
        String title=TestCase.ADD_TEST_CASE.getTitle();
        boolean completed=TestCase.ADD_TEST_CASE.isCompleted();

        Todo todo=todoRepository.save(new Todo(title, completed));

        String updateUrl=TestCase.UPDATE_Test_CASE.getUrl();
        String modifiedTitle=TestCase.UPDATE_Test_CASE.getTitle();
        boolean modifiedCompleted=TestCase.UPDATE_Test_CASE.isCompleted();
        RequestTodo request=new RequestTodo(modifiedTitle,modifiedCompleted);

        ResultActions result=mockMvc.perform(put(updateUrl,todo.getId())
                .content(objectMapper.writeValueAsString(request))
                .contentType(MediaType.APPLICATION_JSON_VALUE));

        result.andExpect(status().isOk());

        Todo modifiedTodo=todoRepository.findById(todo.getId())
                .orElseThrow(()->new CustomException(ErrorCode.TODO_NOT_FOUND));
        assertThat(modifiedTodo.getTitle()).isEqualTo(modifiedTitle);
        assertThat(modifiedTodo.isCompleted()).isEqualTo(modifiedCompleted);
    }

}