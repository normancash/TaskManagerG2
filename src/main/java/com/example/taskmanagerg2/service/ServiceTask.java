package com.example.taskmanagerg2.service;

import com.example.taskmanagerg2.model.Task;
import com.example.taskmanagerg2.repository.RepositoryTask;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ServiceTask {

    private final RepositoryTask repo;

    public ServiceTask(RepositoryTask repo) {
        this.repo = repo;
    }

    public List<Task> findAll(){
        return repo.findAll();
    }

    public Task findById(UUID id){
        return repo.findById(id)
                .orElseThrow(
                        ()->new RuntimeException("NO existe entidad con el id:" + id)
                );
    }

    public Task save(Task task){
        return repo.save(task);
    }
}
