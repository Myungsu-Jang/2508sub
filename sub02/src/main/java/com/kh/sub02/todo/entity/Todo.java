package com.kh.sub02.todo.entity;

import com.kh.sub02.member.entity.Member;
import com.kh.sub02.todo.dto.TodoDto;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Table(name = "TODO")
@Getter
public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long no;
    @Column(nullable = false,length = 200)
    private String title;
    @Column(nullable = false)
    private String content;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "writerNo", nullable = false)
    private Member writer;

    private String delYn;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Todo() {
        delYn = "N";
        createdAt = LocalDateTime.now();
    }

    public static Todo from(TodoDto dto, Member writer){
        Todo entity = new Todo();
        entity.title = dto.getTitle();
        entity.content = dto.getContent();
        entity.writer = writer;
        return entity;
    }

    public void delete() {
        this.delYn = "Y";
        this.updatedAt = LocalDateTime.now();
    }

    public void update(TodoDto dto) {
        this.title = dto.getTitle();
        this.content = dto.getContent();
        this.updatedAt = LocalDateTime.now();
    }

}
