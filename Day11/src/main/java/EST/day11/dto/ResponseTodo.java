package EST.day11.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResponseTodo {
    private Long id;
    private String title;
    private boolean completed;
}
