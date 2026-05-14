package app;

import config.JPAUtil;
import java.io.File;
import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {

        URL fxmlUrl = getClass().getResource("/views/Enrollment.fxml");

        if (fxmlUrl == null) {
            fxmlUrl = new File("src/views/Enrollment.fxml").toURI().toURL();
        }

        Parent root = FXMLLoader.load(fxmlUrl);

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Student Course Enrollment System - JPA");
        stage.show();
    }

    @Override
    public void stop() {
        JPAUtil.close();
    }
}