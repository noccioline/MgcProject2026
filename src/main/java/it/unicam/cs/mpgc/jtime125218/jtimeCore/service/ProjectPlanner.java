package it.unicam.cs.mpgc.jtime125218.jtimeCore.service;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.Project;

import java.time.LocalDateTime;

public class ProjectPlanner implements Planner<Project> {

    @Override
    public Project createActivity(String name, String description) {
        return new Project(name, description);
    }

    @Override
    public void validateActivity(Project project) {
        if (project.getName() == null || project.getName().isEmpty())
            throw new IllegalArgumentException("Project name is empty");
        if (project.getDescription() == null || project.getDescription().length() < 10) {
            throw new IllegalArgumentException(
                    "Project description too short"
            );
        }
    }

    @Override
    public void scheduleActivity(Project project, LocalDateTime scheduledCompletion) {
        if (scheduledCompletion == null || scheduledCompletion.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Invalid scheduled completion date");
        }
        project.getTiming().setScheduledCompletion(scheduledCompletion);
    }
}

