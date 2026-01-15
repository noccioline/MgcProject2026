package it.unicam.cs.mpgc.jtime125218.jtimeDesktop.view;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.GeneralActivity;
import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.Project;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class ActivityView {

    private final VBox root;

    private final TextField projectNameField = new TextField();
    private final TextField projectDescField = new TextField();
    private final Button addProjectButton = new Button("Add Project");

    private final TextField taskNameField = new TextField();
    private final TextField taskDescField = new TextField();
    private final ComboBox<Project> projectSelector = new ComboBox<>();
    private final Button addTaskButton = new Button("Add Task");

    private final ListView<GeneralActivity> activitiesList = new ListView<>();

    private final DatePicker projectDatePicker = new DatePicker();
    private final DatePicker taskDatePicker = new DatePicker();

    private final TextArea detailsArea = new TextArea();

    private final Button completeButton = new Button("Complete");
    private final Button deleteButton = new Button("Delete");
    private final HBox actionBar = new HBox(10, completeButton, deleteButton);

    public ActivityView() {
        root = new VBox(10);
        root.setPadding(new Insets(10));
        buildUI();
    }

    private void buildUI() {

        projectNameField.setPromptText("Project name");
        projectDescField.setPromptText("Project description");

        taskNameField.setPromptText("Task name");
        taskDescField.setPromptText("Task description");
        projectSelector.setPromptText("Assign to project (optional)");

        detailsArea.setEditable(false);
        detailsArea.setPrefHeight(350);
        VBox.setVgrow(detailsArea, Priority.ALWAYS);

        HBox projectBox = new HBox(5,
                projectNameField,
                projectDescField,
                projectDatePicker,
                addProjectButton
        );

        HBox taskBox = new HBox(5,
                taskNameField,
                taskDescField,
                projectSelector,
                taskDatePicker,
                addTaskButton
        );

        actionBar.setPadding(new Insets(5));
        root.getChildren().addAll(
                projectBox,
                taskBox,
                activitiesList,
                detailsArea,
                actionBar
        );
    }

    public Parent getView() {
        return root;
    }

    public TextField getProjectNameField() {
        return projectNameField;
    }

    public TextField getProjectDescField() {
        return projectDescField;
    }

    public Button getAddProjectButton() {
        return addProjectButton;
    }

    public TextField getTaskNameField() {
        return taskNameField;
    }

    public TextField getTaskDescField() {
        return taskDescField;
    }

    public ComboBox<Project> getProjectSelector() {
        return projectSelector;
    }

    public Button getAddTaskButton() {
        return addTaskButton;
    }

    public ListView<GeneralActivity> getActivitiesList() {
        return activitiesList;
    }

    public DatePicker getProjectDatePicker() {
        return projectDatePicker;
    }

    public DatePicker getTaskDatePicker() {
        return taskDatePicker;
    }

    public TextArea getDetailsArea() {
        return detailsArea;
    }

    public Button getDeleteButton() {
        return deleteButton;
    }

    public Button getCompleteButton() {
        return completeButton;
    }

}
