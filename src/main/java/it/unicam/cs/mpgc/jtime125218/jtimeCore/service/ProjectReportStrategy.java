package it.unicam.cs.mpgc.jtime125218.jtimeCore.service;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.GeneralActivity;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.Project;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.ProjectReport;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.Report;

import java.util.List;
import java.util.Optional;

public class ProjectReportStrategy implements ReportStrategy<ProjectReport> {

    private final Project project;

    public ProjectReportStrategy(Project project) {
        this.project = project;
    }

    @Override
    public ProjectReport generate() {
        List<GeneralActivity> activities = Optional.ofNullable(project.getActivities())
                .orElse(List.of())
                .stream()
                .toList();

        return new ProjectReport(project, activities);
    }
}

