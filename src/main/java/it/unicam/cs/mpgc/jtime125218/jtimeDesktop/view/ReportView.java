package it.unicam.cs.mpgc.jtime125218.jtimeDesktop.view;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.Project;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ReportView {

    private final VBox root;

    private final Label titleLabel = new Label("Reports");

    private final ComboBox<Project> projectSelector = new ComboBox<>();
    private final Button projectReportButton =
            new Button("Generate Project Report");

    private final DatePicker fromDatePicker = new DatePicker();
    private final DatePicker toDatePicker = new DatePicker();
    private final Button timeReportButton =
            new Button("Generate Time Report");

    private final TextArea reportOutput = new TextArea();

    public ReportView() {
        root = new VBox(10);
        root.setPadding(new Insets(10));
        buildUI();
    }

    private void buildUI() {

        fromDatePicker.setPromptText("From");
        toDatePicker.setPromptText("To");
        projectSelector.setPromptText("Select project");

        reportOutput.setEditable(false);
        reportOutput.setPrefHeight(200);

        HBox projectReportBox = new HBox(5,
                projectSelector,
                projectReportButton);
        HBox timeReportBox = new HBox(5,
                fromDatePicker,
                toDatePicker,
                timeReportButton
        );

        root.getChildren().addAll(
                titleLabel,
                projectReportBox,
                timeReportBox,
                reportOutput
        );
    }

    public Parent getView() {
        return root;
    }

    public ComboBox<Project> getProjectSelector() {
        return projectSelector;
    }

    public Button getProjectReportButton() {
        return projectReportButton;
    }

    public DatePicker getFromDatePicker() {
        return fromDatePicker;
    }

    public DatePicker getToDatePicker() {
        return toDatePicker;
    }

    public Button getTimeReportButton() {
        return timeReportButton;
    }

    public TextArea getReportOutput() {
        return reportOutput;
    }
}
