package it.unicam.cs.mpgc.jtime125218.jtimeCore.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TimeReport implements Report {

    @Transient
    private List<GeneralActivity> activities = new ArrayList<>();
    private LocalDateTime start;
    private LocalDateTime end;

    public TimeReport( LocalDateTime start, LocalDateTime end, List<GeneralActivity> activities ) {
        this.start = start;
        this.end = end;
        this.activities = activities != null ? List.copyOf(activities) : List.of();
    }

    public LocalDateTime getStart() {
        return start;
    }

    public LocalDateTime getEnd() {
        return end;
    }

    public List<GeneralActivity> getActivities() {
        return activities;
    }
}
