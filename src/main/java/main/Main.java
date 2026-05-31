package main;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/menu.fxml"));
        Scene scene = new Scene(loader.load());
        scene.getStylesheets().add(getClass().getResource("/css/estilo.css").toExternalForm());
        stage.setTitle("Calc V2");
        stage.setScene(scene);
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        scene.setFill(javafx.scene.paint.Color.TRANSPARENT);
        stage.initStyle(javafx.stage.StageStyle.TRANSPARENT);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}