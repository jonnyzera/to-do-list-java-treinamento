package br.com.testes.todolist.task.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.testes.todolist.task.model.TaskModel;
import br.com.testes.todolist.task.repository.TaskRepository;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository tasRepository){
        this.taskRepository = tasRepository;
    }

    @PostMapping("/")
    public TaskModel createTask(@RequestBody TaskModel taskModel){

        System.out.println("Chegou no controller");
        
        // Gerar uma tarefa no banco de dados
        var task = this.taskRepository.save(taskModel);
        return task;
    }
}
