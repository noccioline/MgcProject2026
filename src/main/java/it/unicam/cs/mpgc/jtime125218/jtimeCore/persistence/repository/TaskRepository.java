package it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.Task;

import java.util.List;

public interface TaskRepository {
    Task save(Task task);
    Task findByName(String name);
    List<Task> findAllTasks();
}
