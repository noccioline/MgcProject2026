package it.unicam.cs.mpgc.jtime125218.jtimeCore.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "activiti_timings")
public class ActivityTiming {

    @Id
    @GeneratedValue
    private Long id;

    @OneToOne(mappedBy = "timing", optional = false)
    private GeneralActivity activity;

    private LocalDateTime completion;
    private LocalDateTime scheduledCompletion;

    public ActivityTiming() {}

    public LocalDateTime getScheduledCompletion() {
        return this.scheduledCompletion;
    }

    public LocalDateTime getCompletion() { return this.completion; }

    public void setCompletion(LocalDateTime dateTime) {
        this.completion = dateTime;
    }

    public void setScheduledCompletion(LocalDateTime scheduledCompletion) {
        this.scheduledCompletion = scheduledCompletion;
    }

    public void setActivity(GeneralActivity generalActivity) {
        this.activity = generalActivity;
    }
}
