package EST.day11.dto;

import EST.day11.domain.Todo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RequestTodo {
    //값 입력시 id는 자동으로 정해지기 때문에 명시하지 않는다
    private String title;
    private boolean completed;

    public Todo toEntity(){

        return Todo.builder()
                .title(this.title)
                .completed(this.completed)
                .build();
    }
}
