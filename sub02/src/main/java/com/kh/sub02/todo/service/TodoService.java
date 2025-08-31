package com.kh.sub02.todo.service;

import com.kh.sub02.member.entity.Member;
import com.kh.sub02.member.repository.MemberRepository;
import com.kh.sub02.todo.dto.TodoDto;
import com.kh.sub02.todo.entity.Todo;
import com.kh.sub02.todo.exception.TodoException;
import com.kh.sub02.todo.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class TodoService {
    private final TodoRepository repository;
    private final MemberRepository memberRepository;
    public Long insert(TodoDto dto) {
        Member memberEntity = memberRepository.findByNo(dto.getWriterNo());
        Todo entity = Todo.from(dto, memberEntity);
        repository.insert(entity);
        return entity.getNo();
    }


    public TodoDto findTodoByNo(Long no) {
        Todo entity = repository.findBoardByNo(no);
        return TodoDto.from(entity);
    }

    public List<TodoDto> findTodoAll() {
        List<Todo> entityList = repository.findBoardAll();
        return entityList.stream().map(TodoDto::from).toList();
    }

    public void delete(Long no) {
        Todo entity = repository.findBoardByNo(no);
        if(no == null){
            throw new TodoException("[Todo-delete]");
        }
        entity.delete();
    }

    public void update(TodoDto dto) {
        Todo entity = repository.findBoardByNo(dto.getNo());
        if(dto.getNo() == null){
            throw new TodoException("[Todo-update]");
        }
        entity.update(dto);
    }
}
