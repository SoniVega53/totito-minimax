package com.sonivega.totitosv;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class TotitoApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(TotitoApplication.class.getResource("totito-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Totito!");
        stage.setResizable(false);

       // stage.initStyle(StageStyle.UNDECORATED);
        stage.setScene(scene);

        stage.show();
    }
}
