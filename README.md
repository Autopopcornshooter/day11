# Todo 실습

## Entity
### Todo
- id(Long)
- title(String)
- completed(boolean)

id는 autoIncrease 처리하여 생성자는 title, completed 두개의 파라미터만 가진다

update 함수에도 title, completed 파라미터를 넘겨 id를 그대로 두고 값만 변경되도록 처리

## DTO
### RequestTodo
add, update(POST, PUT) 처리시 사용되는 dto => id를 제외한 title, completed를 필드로 둔다
### ResponseTodo
FindAll, FindByID (GET) 처리 시 사용되는 dto => 엔티티의 id를 포함한 모든 필드 정보를 가지고 있다.


## Service
value의 값 출력을 위한 Get은 ResponseTodo dto를 사용해 id를 제외한 객체를 반환해 준다.

update, add같이 log를 확인하기 위해 필요한 동작은 Entity를 반환해 id값까지 확인이 가능하도록 처리함


## API 명세
### Endpoint 
- GET/Todos
    - 할 일 목록 조회(id), 모든 할 일 목록 조회
- POST/Todo
- PUT/Todo
- Delete/Todo
