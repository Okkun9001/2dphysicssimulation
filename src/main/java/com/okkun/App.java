package com.okkun;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    public static final double SCALE = 0;
    public static Stage stage;
    public static void main(String[] args) { launch(args); }

    @Override
    public void start(Stage primaryStage) throws Exception {
        stage = primaryStage;
        
        SimWindow layout = new SimWindow();
        
        Scene scene = new Scene(layout, layout.getPrefWidth(), layout.getPrefHeight());
        
        layout.setFocusTraversable(true);
        layout.requestFocus();
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}