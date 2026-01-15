package it.unicam.cs.mpgc.jtime125218.jtimeCore.service;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.GeneralActivity;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.TimeReport;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository.ActivityTimingRepository;

import java.time.LocalDateTime;
import java.util.List;

public class TimeReportStrategy implements ReportStrategy<TimeReport> {

    private final LocalDateTime start;
    private final LocalDateTime end;
    private final ActivityTimingRepository timingRepo;

    public TimeReportStrategy(ActivityTimingRepository timingRepo, LocalDateTime start, LocalDateTime end) {
        this.timingRepo = timingRepo;
        this.start = start;
        this.end = end;
    }

    @Override
    public TimeReport generate() {

        List<GeneralActivity> activities =
                timingRepo.findActivitiesInRange(start, end);

        return new TimeReport(start, end, activities);
    }
}

