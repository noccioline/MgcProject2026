package it.unicam.cs.mpgc.jtime125218.jtimeCore.service;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.GeneralActivity;

import java.time.LocalDateTime;

public interface Planner<T extends GeneralActivity> {

    T createActivity(String name, String description);

    void validateActivity(T activity);

    void scheduleActivity(T activity, LocalDateTime scheduledCompletion);

}

