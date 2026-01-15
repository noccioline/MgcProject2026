package it.unicam.cs.mpgc.jtime125218.jtimeCore.model;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.enums.ActivityStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class GeneralActivity implements Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    @Enumerated(EnumType.STRING)
    private ActivityStatus status = ActivityStatus.ACTIVE;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true, optional = false)
    @JoinColumn(name = "activity_id", nullable = false)
    private ActivityTiming timing = new ActivityTiming();

    public GeneralActivity() {}

    public GeneralActivity(String name, String description) {
        this.name = name;
        this.description = description;
        this.timing.setActivity(this);
    }

    public void complete() {
        if (isCompleted()) {
            throw new IllegalStateException("Activity already completed");
        }
        timing.setCompletion(LocalDateTime.now());
        status = ActivityStatus.COMPLETED;
    }

    public boolean isCompleted() {
        return status == ActivityStatus.COMPLETED;
    }

    public LocalDateTime getCompletion() {
        return timing.getCompletion();
    }

    public LocalDateTime getScheduledCompletion() {
        return timing.getScheduledCompletion();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public ActivityTiming getTiming() {
        return timing;
    }

    @Override
    public String toString() {
        return this.name;
    }
}

