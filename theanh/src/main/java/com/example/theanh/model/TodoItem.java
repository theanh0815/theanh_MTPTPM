package com.example.theanh.model;

import java.time.LocalDateTime;

public class TodoItem {
    private Long id;
    private String title;
    private String description;
    private String status; // "Pending" or "Completed"
    private LocalDateTime createdDate;

    public TodoItem() {
        this.createdDate = LocalDateTime.now();
        this.status = "Pending";
    }

    public TodoItem(Long id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = "Pending";
        this.createdDate = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }
}
