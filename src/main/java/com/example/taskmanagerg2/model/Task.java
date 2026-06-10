package com.example.taskmanagerg2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;

@Entity
@Table(name="task")
public class Task extends BaseEntity{

    @NotEmpty(message = "El titulo no puede estar vacio")
    private String title;
    @NotEmpty(message = "La descripcion no puede estar vacia")
    private String description;
    private boolean completed = false;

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

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
