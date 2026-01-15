package it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository.jpa;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.GeneralActivity;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository.GeneralActivityRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

public class JpaGeneralActivityRepository implements GeneralActivityRepository {
    @PersistenceContext
    private EntityManager em;

    public JpaGeneralActivityRepository(EntityManager em) {
        this.em = em;
    }

    @Override
    public GeneralActivity save(GeneralActivity generalActivity) {
        em.persist(generalActivity);
        return generalActivity;
    }

    @Override
    public GeneralActivity findByName(String name) {
        return em.createQuery(
                        "SELECT g FROM GeneralActivity g WHERE g.name = :name", GeneralActivity.class)
                .setParameter("name", name)
                .getSingleResult();
    }
}
