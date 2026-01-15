package it.unicam.cs.mpgc.jtime125218.jtimeDesktop.view;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.GeneralActivity;
import javafx.event.Event;
import javafx.event.EventType;

public class ActivityCompleteEvent extends Event {

    public static final EventType<ActivityCompleteEvent> COMPLETE =
            new EventType<>(Event.ANY, "ACTIVITY_COMPLETE");

    private final GeneralActivity activity;

    public ActivityCompleteEvent(GeneralActivity activity) {
        super(COMPLETE);
        this.activity = activity;
    }

    public GeneralActivity getActivity() {
        return activity;
    }
}
