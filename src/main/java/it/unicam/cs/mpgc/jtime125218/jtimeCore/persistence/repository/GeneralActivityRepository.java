package it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.GeneralActivity;

public interface GeneralActivityRepository {
    GeneralActivity save(GeneralActivity generalActivity);
    GeneralActivity findByName(String name);
}
