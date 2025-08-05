package com.okkun;

import com.okkun.physics.RigidBody2D;
import com.okkun.physics.World2D;
import com.okkun.utilities.InputHandler;

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.InputEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class SimWindow  extends Pane{

    public static final int WIDTH = 1200;
    public static final int HEIGHT = 800;
    public static final int FPS = 60;
    public static final int originalTileSize = 16;
    public static final int TILE_SIZE = 32;
    public static final double SCALE = TILE_SIZE/originalTileSize;
    private long lastUpdate = 0;
    private double accumulatedTime = 0;
    String fpsDisplay = "FPS: 0";
    
    Canvas canvas = new Canvas(WIDTH, HEIGHT);
    GraphicsContext gc = canvas.getGraphicsContext2D();
    private static World2D world = new World2D();
    InputHandler input = new InputHandler();
    Player player = new Player(input);
    Camera camera = new Camera(input, player);

    TileManager tileManager = new TileManager(camera);

    RigidBody2D test;
 
    public SimWindow() {
        setPrefSize(WIDTH, HEIGHT);
        setStyle("-fx-background-color: #3dd085;");
        getChildren().addAll(canvas);
        this.addEventHandler(InputEvent.ANY, input);

        startLoop();
    }

    private void startLoop(){
        new AnimationTimer() {
            double currntFPS = 0;
            @Override
            public void handle(long now) {
                if (lastUpdate == 0) {
                    lastUpdate = now;
                    return;
                }

                long elapsedNanos = now - lastUpdate;
                double dt = elapsedNanos / 1_000_000_000.0;

                accumulatedTime += dt;

                while (accumulatedTime >= (1.0 / FPS)) {
                    update(dt*FPS); // Update with fixed time step
                    accumulatedTime -= (1.0 / FPS);
                }
                redraw();

                currntFPS = 1.0 / dt;
                fpsDisplay = String.format("FPS: %.0f", Math.min(currntFPS, FPS));

                lastUpdate = now;
            }
        }.start();
    }

    private void update(double dt){

        player.update();
        
        
        world.Step(dt, 12);
        camera.update(dt);
    }

    private void redraw(){
        gc.clearRect(0, 0, WIDTH, HEIGHT);
        render(gc);
    }
    private void render(GraphicsContext gc){
        
        tileManager.render(gc);


        player.render(gc, camera);
        
        
        camera.render(gc);
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(1);
        gc.strokeText(fpsDisplay, 10, 10);

        //Center lines
        // gc.strokeLine(WIDTH/2, 0, WIDTH/2, HEIGHT);
        // gc.strokeLine(0, HEIGHT/2, WIDTH, HEIGHT/2);
    }

    public static void addBodyToWorld(RigidBody2D rb){ world.AddBody(rb); }
}
