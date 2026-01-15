package it.unicam.cs.mpgc.jtime125218.jtimeCore.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "projects")
public class Project extends GeneralActivity {

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "project_id")
    private final List<GeneralActivity> activities = new ArrayList<>();

    public Project(String name, String description) {
        super(name, description);
    }

    public Project() {
    }

    public void addActivity(GeneralActivity activity) {
        if (this.isCompleted()) {
            throw new IllegalStateException("Can't add activity, project completed");
        }
        if (activities.contains(activity)) {
            throw new IllegalArgumentException("Activity already in the project");
        }
        activities.add(activity);
    }

    public List<GeneralActivity> getActivities() {
        return List.copyOf(activities);
    }
}
