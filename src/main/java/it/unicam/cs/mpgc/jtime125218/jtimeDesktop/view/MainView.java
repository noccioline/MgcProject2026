package it.unicam.cs.mpgc.jtime125218.jtimeDesktop.view;

import it.unicam.cs.mpgc.jtime125218.jtimeDesktop.controller.ActivityController;
import it.unicam.cs.mpgc.jtime125218.jtimeDesktop.controller.ReportController;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainView {

    private final Stage stage;

    private final ActivityView activityView;
    private final ReportView reportView;

    public MainView(Stage stage) {
        this.stage = stage;

        this.activityView = new ActivityView();
        this.reportView = new ReportView();

        new ActivityController(activityView);
        new ReportController(reportView);

        buildUI();
    }

    private void buildUI() {

        MenuBar menuBar = new MenuBar();
        Menu menu = new Menu("Menu");

        MenuItem activitiesItem = new MenuItem("Activities");
        MenuItem reportsItem = new MenuItem("Reports");

        menu.getItems().addAll(activitiesItem, reportsItem);
        menuBar.getMenus().add(menu);

        StackPane contentPane = new StackPane(
                activityView.getView(),
                reportView.getView()
        );

        reportView.getView().setVisible(false);

        activitiesItem.setOnAction(e -> {
            activityView.getView().setVisible(true);
            reportView.getView().setVisible(false);
        });

        reportsItem.setOnAction(e -> {
            activityView.getView().setVisible(false);
            reportView.getView().setVisible(true);
        });

        VBox root = new VBox(menuBar, contentPane);

        stage.setScene(new Scene(root, 750, 500));
        stage.setTitle("Planner App");
        stage.show();
    }
}
