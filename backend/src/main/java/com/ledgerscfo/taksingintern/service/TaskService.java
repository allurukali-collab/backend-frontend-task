package com.ledgerscfo.taksingintern.service;

import com.ledgerscfo.taksingintern.dto.CreateTaskRequest;
import com.ledgerscfo.taksingintern.dto.TaskResponse;
import com.ledgerscfo.taksingintern.entity.Client;
import com.ledgerscfo.taksingintern.entity.ComplianceTask;
import com.ledgerscfo.taksingintern.entity.TaskStatus;
import com.ledgerscfo.taksingintern.exception.ResourceNotFoundException;
import com.ledgerscfo.taksingintern.repository.ComplianceTaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final ComplianceTaskRepository taskRepository;
    private final ClientService clientService;

    public TaskService(ComplianceTaskRepository taskRepository, ClientService clientService) {
        this.taskRepository = taskRepository;
        this.clientService = clientService;
    }

    public List<TaskResponse> getTasksForClient(Long clientId) {
        clientService.getClientById(clientId);
        return taskRepository.findByClientIdOrderByDueDateAsc(clientId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public TaskResponse createTask(Long clientId, CreateTaskRequest request) {
        Client client = clientService.getClientById(clientId);

        ComplianceTask task = new ComplianceTask(
                client,
                request.getTitle(),
                request.getDescription(),
                request.getCategory(),
                request.getDueDate(),
                request.getStatus(),
                request.getPriority()
        );

        return toResponse(taskRepository.save(task));
    }

    public TaskResponse updateTaskStatus(Long taskId, TaskStatus status) {
        ComplianceTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));

        task.setStatus(status);
        return toResponse(taskRepository.save(task));
    }

    private TaskResponse toResponse(ComplianceTask task) {
        boolean overdue = task.getStatus() != TaskStatus.COMPLETED && task.getDueDate().isBefore(LocalDate.now());
        return new TaskResponse(
                task.getId(),
                task.getClient().getId(),
                task.getClient().getCompanyName(),
                task.getTitle(),
                task.getDescription(),
                task.getCategory(),
                task.getDueDate(),
                task.getStatus(),
                task.getPriority(),
                overdue
        );
    }
}
