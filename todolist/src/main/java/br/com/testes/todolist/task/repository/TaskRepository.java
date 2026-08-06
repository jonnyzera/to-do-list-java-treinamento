package br.com.testes.todolist.task.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.testes.todolist.task.model.TaskModel;

public interface TaskRepository extends JpaRepository<TaskModel, UUID> {
    
}
