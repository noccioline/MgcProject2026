package it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository.jpa;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.Task;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository.TaskRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

public class JpaTaskRepository implements TaskRepository {
    @PersistenceContext
    private EntityManager em;

    public JpaTaskRepository(EntityManager entityManager) {
        this.em = entityManager;
    }

    @Override
    public Task save(Task task) {
        em.persist(task);
        return task;
    }

    @Override
    public Task findByName(String name) {
        return em.createQuery(
                        "SELECT t FROM Task t WHERE t.name = :name", Task.class)
                .setParameter("name", name)
                .getSingleResult();
    }

    @Override
    public List<Task> findAllTasks() {
        return em.createQuery(
                "SELECT t FROM Task t", Task.class
        ).getResultList();
    }
}
