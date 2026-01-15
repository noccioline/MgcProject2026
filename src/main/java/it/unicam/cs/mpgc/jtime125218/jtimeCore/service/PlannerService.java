package it.unicam.cs.mpgc.jtime125218.jtimeCore.service;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.*;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository.ProjectRepository;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository.TaskRepository;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository.jpa.JpaProjectRepository;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository.jpa.JpaTaskRepository;
import jakarta.persistence.EntityManager;

import java.time.LocalDateTime;
import java.util.List;

public class PlannerService {

    private final EntityManager em;

    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;

    public PlannerService(EntityManager em) {
        this.em = em;
        this.projectRepository = new JpaProjectRepository(em);
        this.taskRepository = new JpaTaskRepository(em);
    }

    public List<Project> findAllProjects() {
        return projectRepository.findAllProjects();
    }

    public List<Task> findAllTasks() {
        return taskRepository.findAllTasks();
    }

    public void assignTaskToProject(TaskPlanner taskPlanner, Task task, Project project) {
        em.getTransaction().begin();
        try {
            Task managedTask = em.find(Task.class, task.getId());
            Project managedProject = em.find(Project.class, project.getId());

            if (managedTask == null || managedProject == null) {
                throw new IllegalArgumentException("Task or project not found");
            }

            taskPlanner.assignTaskToProject(managedTask, managedProject);

            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }

    public <T extends GeneralActivity> T createActivity(
            Planner<T> planner,
            String name,
            String description
    ) {
        em.getTransaction().begin();
        try {
            T activity = planner.createActivity(name, description);
            planner.validateActivity(activity);
            em.persist(activity);
            em.getTransaction().commit();
            return activity;
        } catch (RuntimeException ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }

    public <T extends GeneralActivity> void scheduleActivity( Planner<T> planner, T activity, LocalDateTime scheduledCompletion) {
        if (activity == null || scheduledCompletion == null) {
            throw new IllegalArgumentException("Invalid scheduling data");
        }

        em.getTransaction().begin();
        try {
            T managed =
                    em.find((Class<T>) activity.getClass(), activity.getId());

            if (managed == null) {
                throw new IllegalArgumentException("Activity not found");
            }

            planner.scheduleActivity(managed, scheduledCompletion);

            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }

    public void completeActivity(GeneralActivity activity) {
        em.getTransaction().begin();
        try {
            GeneralActivity managed =
                    em.find(GeneralActivity.class, activity.getId());

            if (managed == null) {
                throw new IllegalArgumentException("Activity not found");
            }

            managed.complete();
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }

    public void deleteActivity(GeneralActivity activity) {
        if (activity == null) {
            throw new IllegalArgumentException("Activity not found");
        }
        em.getTransaction().begin();
        try {
            GeneralActivity managed =  em.find(GeneralActivity.class, activity.getId());
            if (managed == null) {
                throw new IllegalArgumentException("Activity not found");
            }
            em.remove(managed);
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }
}
