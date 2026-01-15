package it.unicam.cs.mpgc.jtime125218.jtimeCore.model;

import java.time.LocalDateTime;

public interface Activity {
    void complete();
    boolean isCompleted();

    /**
     * Data prevista per completamento.
     * @return null se non schedulata
     */
    LocalDateTime getScheduledCompletion();

    /**
     * Data effettiva di completamento.
     * @return null se non completata
     */
    LocalDateTime getCompletion();
}
