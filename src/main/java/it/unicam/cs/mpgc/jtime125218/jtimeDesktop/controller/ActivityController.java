package it.unicam.cs.mpgc.jtime125218.jtimeDesktop.controller;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.*;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.JPAUtil;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.service.*;
import it.unicam.cs.mpgc.jtime125218.jtimeDesktop.view.ActivityCompleteEvent;
import it.unicam.cs.mpgc.jtime125218.jtimeDesktop.view.ActivityView;
import javafx.beans.binding.Bindings;
import javafx.scene.control.Alert;

import java.time.LocalDateTime;

public class ActivityController {

    private final ActivityView view;
    private final PlannerService plannerService;

    private final Planner<Project> projectPlanner = new ProjectPlanner();
    private final Planner<Task> taskPlanner = new TaskPlanner();

    public ActivityController(ActivityView view) {
        this.view = view;
        this.plannerService = new PlannerService(JPAUtil.getEntityManager());
        bindEvents();
        bindButtonState();
        loadInitialData();
    }

    private void bindButtonState() {

        var selection =
                view.getActivitiesList()
                        .getSelectionModel()
                        .selectedItemProperty();

        view.getDeleteButton().disableProperty().bind(
                selection.isNull()
        );

        view.getCompleteButton().disableProperty().bind(
                selection.isNull()
                        .or(
                                selection.isNotNull().and(
                                        Bindings.createBooleanBinding(
                                                () -> selection.get().isCompleted(),
                                                selection
                                        )
                                )
                        )
        );
    }

    private void bindEvents() {

        view.getAddProjectButton()
                .setOnAction(e -> handleAddProject());

        view.getAddTaskButton()
                .setOnAction(e -> handleAddTask());

        view.getDeleteButton()
                        .setOnAction(e -> handleDeleteActivity());

        view.getCompleteButton()
                        .setOnAction(e -> handleCompleteActivity());

        view.getActivitiesList()
                .addEventHandler(
                        ActivityCompleteEvent.COMPLETE,
                        e -> handleCompleteActivity()
                );

        view.getActivitiesList()
                .getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, old, selected) -> showDetails(selected));
    }

    private void loadInitialData() {

        view.getActivitiesList()
                .getItems()
                .addAll(plannerService.findAllProjects());

        view.getActivitiesList()
                .getItems()
                .addAll(plannerService.findAllTasks());

        view.getProjectSelector()
                .getItems()
                .addAll(
                        plannerService.findAllProjects()
                                .stream()
                                .filter(p -> !p.isCompleted())
                                .toList()
                );
    }

    private void handleAddProject() {
        try {
            String name = view.getProjectNameField().getText();
            String desc = view.getProjectDescField().getText();

            Project project =
                    plannerService.createActivity(projectPlanner, name, desc);

            if (view.getProjectDatePicker().getValue() != null) {
                LocalDateTime scheduled =
                        view.getProjectDatePicker()
                                .getValue()
                                .atStartOfDay();

                plannerService.scheduleActivity(projectPlanner, project, scheduled);
            }

            view.getActivitiesList().getItems().add(project);
            view.getProjectSelector().getItems().add(project);

            view.getProjectNameField().clear();
            view.getProjectDescField().clear();
            view.getProjectDatePicker().setValue(null);

        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void handleAddTask() {
        try {
            String name = view.getTaskNameField().getText();
            String desc = view.getTaskDescField().getText();

            Task task =
                    plannerService.createActivity(taskPlanner, name, desc);

            Project selectedProject = view.getProjectSelector().getValue();
            if (selectedProject != null) {
                plannerService.assignTaskToProject((TaskPlanner) taskPlanner, task, selectedProject);
            }

            if (view.getTaskDatePicker().getValue() != null) {
                LocalDateTime scheduled =
                        view.getTaskDatePicker()
                                .getValue()
                                .atStartOfDay();

                plannerService.scheduleActivity(taskPlanner, task, scheduled);
            }

            view.getActivitiesList().getItems().add(task);

            view.getTaskNameField().clear();
            view.getTaskDescField().clear();
            view.getTaskDatePicker().setValue(null);
            view.getProjectSelector().setValue(null);

        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void handleCompleteActivity() {
        GeneralActivity activity = view.getActivitiesList().getSelectionModel().getSelectedItem();
        if (activity == null) return;
        plannerService.completeActivity(activity);
        view.getActivitiesList().refresh();
    }

    private void showDetails(GeneralActivity activity) {

        view.getDetailsArea().clear();

        if (activity == null) return;

        ActivityTiming timing = activity.getTiming();

        view.getDetailsArea().appendText(
                "Name: " + activity.getName() + "\n"
        );
        view.getDetailsArea().appendText(
                "Description: " + activity.getDescription() + "\n"
        );

        view.getDetailsArea().appendText(
                "Scheduled date: "
        );
        if (timing.getScheduledCompletion() != null) {
            view.getDetailsArea().appendText(
                timing.getScheduledCompletion().toLocalDate().toString()
            );
        }
        view.getDetailsArea().appendText(
                "\n"
        );

        if (activity.isCompleted()) {
            view.getDetailsArea().appendText(
                    "Completion date: " +
                            activity.getCompletion().toLocalDate() + "\n"
            );
        }

        if (activity instanceof Project project) {
            view.getDetailsArea().appendText("Subtasks:\n");
            for (GeneralActivity a : project.getActivities()) {
                view.getDetailsArea().appendText(
                        " - " + a.getName() + "\n"
                );
            }
        }
    }

    private void handleDeleteActivity() {
        GeneralActivity activity = view.getActivitiesList().getSelectionModel().getSelectedItem();
        if (activity == null) return;
        plannerService.deleteActivity(activity);
        view.getActivitiesList().getItems().remove(activity);
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
