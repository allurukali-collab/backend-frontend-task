package com.ledgerscfo.taksingintern.dto;

import com.ledgerscfo.taksingintern.entity.TaskPriority;
import com.ledgerscfo.taksingintern.entity.TaskStatus;

import java.time.LocalDate;

public class TaskResponse {
    private Long id;
    private Long clientId;
    private String clientName;
    private String title;
    private String description;
    private String category;
    private LocalDate dueDate;
    private TaskStatus status;
    private TaskPriority priority;
    private boolean overdue;

    public TaskResponse() {
    }

    public TaskResponse(Long id, Long clientId, String clientName, String title, String description, String category,
                        LocalDate dueDate, TaskStatus status, TaskPriority priority, boolean overdue) {
        this.id = id;
        this.clientId = clientId;
        this.clientName = clientName;
        this.title = title;
        this.description = description;
        this.category = category;
        this.dueDate = dueDate;
        this.status = status;
        this.priority = priority;
        this.overdue = overdue;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }
    public String getClientName() { return clientName; }
    public void setClientName(String clientName) { this.clientName = clientName; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }
    public TaskPriority getPriority() { return priority; }
    public void setPriority(TaskPriority priority) { this.priority = priority; }
    public boolean isOverdue() { return overdue; }
    public void setOverdue(boolean overdue) { this.overdue = overdue; }
}
