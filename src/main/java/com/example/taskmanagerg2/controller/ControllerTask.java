package com.example.taskmanagerg2.controller;

import com.example.taskmanagerg2.model.Task;
import com.example.taskmanagerg2.service.ServiceTask;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/task")
public class ControllerTask {

    private final ServiceTask service;
    public ControllerTask(ServiceTask service) {
        this.service = service;
    }

    @GetMapping("/all")
    public ResponseEntity<List<Task>> getAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/getId/{id}")
    public ResponseEntity<Task> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping("/save")
    public ResponseEntity<Task> save(@RequestBody @Valid Task task){
        return ResponseEntity.ok(service.save(task));
    }
}
