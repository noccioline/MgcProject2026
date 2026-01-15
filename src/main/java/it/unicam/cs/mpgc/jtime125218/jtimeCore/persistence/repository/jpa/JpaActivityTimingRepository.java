package it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository.jpa;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.GeneralActivity;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository.ActivityTimingRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.time.LocalDateTime;
import java.util.List;

public class JpaActivityTimingRepository implements ActivityTimingRepository {
    @PersistenceContext
    private EntityManager em;

    public JpaActivityTimingRepository(EntityManager em) {
        this.em = em;
    }

    public List<GeneralActivity> findActivitiesInRange(
            LocalDateTime from,
            LocalDateTime to
    ) {
        return em.createQuery(
                        """
                        SELECT t.activity
                        FROM ActivityTiming t
                        WHERE t.scheduledCompletion BETWEEN :from AND :to
                        """,
                        GeneralActivity.class
                )
                .setParameter("from", from)
                .setParameter("to", to)
                .getResultList();
    }
}
