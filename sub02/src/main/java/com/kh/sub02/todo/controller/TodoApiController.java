package com.kh.sub02.todo.controller;

import com.kh.sub02.member.dto.MemberDto;
import com.kh.sub02.todo.dto.TodoDto;
import com.kh.sub02.todo.service.TodoService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/todo")
@RequiredArgsConstructor
public class TodoApiController {
    private final TodoService service;


    @PostMapping
    public Long insert(@RequestBody TodoDto dto){
        dto.setWriterNo(1L);
        return service.insert(dto);
    }

    @GetMapping("{no}")
    public TodoDto findTodoByNo(@PathVariable Long no){
        return service.findTodoByNo(no);
    }

    @GetMapping
    public List<TodoDto> findTodoAll(){
        return service.findTodoAll();
    }

    @DeleteMapping("{no}")
    public void deleteBoardByNo(@PathVariable Long no ){
        service.delete(no);
    }

    @PutMapping
    public void update(@RequestBody TodoDto dto){
        service.update(dto);
    }

}
