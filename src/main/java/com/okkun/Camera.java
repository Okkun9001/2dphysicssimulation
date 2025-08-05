package com.okkun;

import com.okkun.physics.RigidBody2D;
import com.okkun.physics.Vector2D;
import com.okkun.utilities.InputHandler;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Camera {

    @SuppressWarnings("unused")
    private InputHandler input;
    private Player target;
    private Vector2D playerOffset;
    private RigidBody2D targetRB;
    private Vector2D screenPos;
    private Vector2D worldPos;
    @SuppressWarnings("unused")
    private Vector2D velocity;
    private Vector2D offset;
    @SuppressWarnings("unused")
    private double moveSpeed = 8;

    public Camera(InputHandler input, Player target) {
        this.screenPos = new Vector2D(SimWindow.WIDTH/2, SimWindow.HEIGHT/2);
        this.target = target;
        this.playerOffset = target.getOffset();
        this.targetRB = target.getRB();
        this.worldPos = this.targetRB.getPosition();
        this.input = input;
    }

    public void update(double dt){
        // velocity = new Vector2D(0, 0);
        // int dx = 0;
        // int dy = 0;
        // if(input.W_Pressed()){ dy = -1; }
        // if(input.S_Pressed()){ dy = 1; }
        // if(input.A_Pressed()){ dx = -1; }
        // if(input.D_Pressed()){ dx = 1; }
        // if(dx != 0 || dy != 0){
        //     velocity = new Vector2D(dx, dy).normalize().multiply(moveSpeed*(dt));
        // }

        // worldPos = worldPos.add(velocity);
        worldPos = targetRB.getPosition();
        offset = new Vector2D(worldPos.subtract(screenPos));
    }

    public void render(GraphicsContext gc){
        gc.setStroke(Color.RED);
        gc.strokeRect(screenPos.x-10, screenPos.y-10, 20, 20);

    }

    public Vector2D getWorldPos() { return worldPos; }
    public Vector2D getScreenPos() { return screenPos; }
    public Vector2D getOffset() { return offset; }

    public boolean inView(Vector2D worldPos) {
        return worldPos.XYCoordsBigger_Than(offset.add(new Vector2D(-SimWindow.TILE_SIZE, -SimWindow.TILE_SIZE))) == 1
                && offset.add(new Vector2D(-SimWindow.TILE_SIZE, -SimWindow.TILE_SIZE)).XYCoordsBigger_Than(worldPos) == -1;
    }
}
