package com.todogroup.todoapp.repository;

import com.todogroup.todoapp.entity.TodoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoRepository extends JpaRepository<TodoEntity, Long> {
    // You can add custom query methods here if needed
}

