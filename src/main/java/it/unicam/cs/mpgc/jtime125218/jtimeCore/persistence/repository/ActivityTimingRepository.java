package it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.GeneralActivity;

import java.time.LocalDateTime;
import java.util.List;

public interface ActivityTimingRepository {
    List<GeneralActivity> findActivitiesInRange(LocalDateTime from, LocalDateTime to);
}
