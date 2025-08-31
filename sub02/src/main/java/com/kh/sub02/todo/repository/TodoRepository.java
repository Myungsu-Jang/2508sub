package com.kh.sub02.todo.repository;

import com.kh.sub02.todo.entity.Todo;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class TodoRepository {
    private final EntityManager em;
    public void insert(Todo entity) {
        em.persist(entity);
    }

    public Todo findBoardByNo(Long no) {
        return em.find(Todo.class, no);
    }

    public List<Todo> findBoardAll() {
        String jpql = """
                SELECT t FROM Todo t 
                WHERE t.delYn = 'N' 
                ORDER BY t.no DESC 
                """;
        return em
                .createQuery(jpql, Todo.class)
                .getResultList();
    }

}
