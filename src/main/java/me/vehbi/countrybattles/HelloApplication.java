package me.vehbi.countrybattles;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import me.vehbi.countrybattles.util.NotifUtil;

import java.io.IOException;

public class HelloApplication extends Application {
//    public static Stage stage;

    @Override
    public void start(Stage stage) throws IOException {
//        HelloApplication.stage = stage;
        stage.setOnCloseRequest(e -> {
            if (!NotifUtil.showConfirm("Are you sure you want to close the game? Make sure you saved all your progress")) e.consume();
        });
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
//        stage.initStyle(javafx.stage.StageStyle.UNDECORATED);
//        scene.setFill(javafx.scene.paint.Color.TRANSPARENT);
          stage.setTitle("Country Battles");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}