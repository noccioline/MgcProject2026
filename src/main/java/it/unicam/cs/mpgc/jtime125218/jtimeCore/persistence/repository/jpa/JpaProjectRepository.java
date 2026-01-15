package it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository.jpa;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.Project;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository.ProjectRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

public class JpaProjectRepository implements ProjectRepository {
    @PersistenceContext
    private EntityManager em;

    public JpaProjectRepository(EntityManager em) {
        this.em = em;
    }

    @Override
    public Project save(Project project) {
        em.persist(project);
        return project;
    }

    @Override
    public Project findByName(String name) {
        return em.createQuery(
                "SELECT p FROM Project p WHERE p.name = :name", Project.class)
                .setParameter("name", name)
                .getSingleResult();
    }

    @Override
    public List<Project> findAllProjects() {
        return em.createQuery(
                "SELECT p FROM Project p", Project.class
        ).getResultList();
    }
}
