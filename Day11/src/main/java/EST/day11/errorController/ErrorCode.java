package EST.day11.errorController;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {

//EX)
     TODO_NOT_FOUND(HttpStatus.NOT_FOUND,"TODO-001","해당 id의 TODO를 찾을 수 없습니다");


      private final HttpStatus httpStatus;
     private final String code;
     private final String message;
}
