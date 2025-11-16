package com.example.javafxprojects;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.scene.control.TextArea;
public class FXSahe extends Application{
    public void start(Stage pStage) {

        TextArea sahe = new TextArea();
        sahe.setMaxWidth(100);
        sahe.setMaxHeight(100);

        BorderPane pane = new BorderPane();
        pane.setCenter(sahe);

        Scene s = new Scene(pane,400,200);
        pStage.setTitle("Yazı sahəsi");
        pStage.setScene(s);
        pStage.show();
    }
    public static void main(String[] args){
        launch(args);
    }
}
