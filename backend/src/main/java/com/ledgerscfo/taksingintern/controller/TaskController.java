package com.ledgerscfo.taksingintern.controller;

import com.ledgerscfo.taksingintern.dto.CreateTaskRequest;
import com.ledgerscfo.taksingintern.dto.TaskResponse;
import com.ledgerscfo.taksingintern.dto.UpdateTaskStatusRequest;
import com.ledgerscfo.taksingintern.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/clients/{clientId}/tasks")
    public List<TaskResponse> getTasksForClient(@PathVariable Long clientId) {
        return taskService.getTasksForClient(clientId);
    }

    @PostMapping("/clients/{clientId}/tasks")
    public TaskResponse createTask(@PathVariable Long clientId, @Valid @RequestBody CreateTaskRequest request) {
        return taskService.createTask(clientId, request);
    }

    @PatchMapping("/tasks/{taskId}/status")
    public TaskResponse updateTaskStatus(@PathVariable Long taskId, @Valid @RequestBody UpdateTaskStatusRequest request) {
        return taskService.updateTaskStatus(taskId, request.getStatus());
    }
}
