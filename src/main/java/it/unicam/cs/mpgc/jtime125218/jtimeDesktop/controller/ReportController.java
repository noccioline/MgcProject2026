package it.unicam.cs.mpgc.jtime125218.jtimeDesktop.controller;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.GeneralActivity;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.Project;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.ProjectReport;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.TimeReport;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.JPAUtil;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository.jpa.JpaActivityTimingRepository;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.service.*;
import it.unicam.cs.mpgc.jtime125218.jtimeDesktop.view.ReportView;
import javafx.scene.control.Alert;

import java.time.LocalDateTime;

public class ReportController {

    private final ReportView view;
    private final PlannerService plannerService;

    public ReportController(ReportView view) {
        this.view = view;
        this.plannerService = new PlannerService(JPAUtil.getEntityManager());
        bindEvents();
        loadInitialData();
    }

    private void loadInitialData() {
        view.getProjectSelector()
                .getItems()
                .addAll(
                        plannerService.findAllProjects()
                );
    }

    private void bindEvents() {
        view.getProjectReportButton().setOnAction(e -> handleProjectReport());
        view.getTimeReportButton().setOnAction(e -> handleTimeReport());
    }

    private void handleProjectReport() {
        Project selectedProject = view.getProjectSelector().getValue();
        if (selectedProject == null) {
            showError("Select a project");
            return;
        }
        ReportGenerator<ProjectReport> generator = new ReportGenerator<>();
        generator.setStrategy(new ProjectReportStrategy(selectedProject));
        ProjectReport report = generator.generate();

        view.getReportOutput().clear();
        view.getReportOutput().appendText(
                "Project: " + report.getProject().getName() + "\n"
        );
        view.getReportOutput().appendText("Activities:\n");

        for (GeneralActivity a : report.getActivities()) {
            view.getReportOutput().appendText(" - " + a.getName() + "\n");
        }
    }

    private void handleTimeReport() {

        if (view.getFromDatePicker().getValue() == null ||
                view.getToDatePicker().getValue() == null) {
            showError("Select from/to dates");
            return;
        }

        LocalDateTime from =
                view.getFromDatePicker().getValue().atStartOfDay();

        LocalDateTime to =
                view.getToDatePicker().getValue().atTime(23, 59);

        ReportStrategy<TimeReport> strategy =
                new TimeReportStrategy(
                        new JpaActivityTimingRepository(JPAUtil.getEntityManager()),
                        from,
                        to
                );

        ReportGenerator<TimeReport> generator = new ReportGenerator<>();
        generator.setStrategy(strategy);
        TimeReport report = generator.generate();

        view.getReportOutput().clear();
        view.getReportOutput().appendText(
                "Time report from " + report.getStart()
                        + " to " + report.getEnd() + "\n"
        );

        for (GeneralActivity a : report.getActivities()) {
            view.getReportOutput().appendText(" - " + a.getName() + "\n");
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
