package it.unicam.cs.mpgc.jtime125218;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.JPAUtil;
import it.unicam.cs.mpgc.jtime125218.jtimeDesktop.view.MainView;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        JPAUtil.init();
        new MainView(stage);
    }

    @Override
    public void stop() {
        JPAUtil.shutdown();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
