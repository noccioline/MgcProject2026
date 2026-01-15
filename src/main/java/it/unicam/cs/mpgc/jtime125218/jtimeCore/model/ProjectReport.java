package it.unicam.cs.mpgc.jtime125218.jtimeCore.model;

import jakarta.persistence.*;

import java.util.List;

public class ProjectReport implements Report {

    @Transient
    private Project project;
    @Transient
    private List<GeneralActivity> activities;

    public ProjectReport(Project project, List<GeneralActivity> activities) {
        this.project = project;
        this.activities = activities != null ? List.copyOf(activities) : List.of();
    }

    public Project getProject() {
        return project;
    }

    public List<GeneralActivity> getActivities() {
        return activities;
    }
}
