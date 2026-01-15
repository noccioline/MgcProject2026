package it.unicam.cs.mpgc.jtime125218.jtimeCore.service;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.Project;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.Task;

import java.time.LocalDateTime;

public class TaskPlanner implements Planner<Task> {

    @Override
    public Task createActivity(String name, String description) {
        return new Task(name, description);
    }

    @Override
    public void validateActivity(Task task) {
        if (task.getName().length() < 3) {
            throw new IllegalArgumentException(
                    "Task name too short"
            );
        }
    }

    @Override
    public void scheduleActivity(Task task, LocalDateTime scheduledCompletion) {
        task.getTiming().setScheduledCompletion(scheduledCompletion);
    }

    public void assignTaskToProject(Task task, Project project) {
        if (task == null || project == null) {
            throw new IllegalArgumentException("Task or project not found");
        }
        project.addActivity(task);
    }
}

