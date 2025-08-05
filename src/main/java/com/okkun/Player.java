package com.okkun;

import com.okkun.physics.Math2D;
import com.okkun.physics.RigidBody2D;
import com.okkun.physics.Vector2D;
import com.okkun.utilities.InputHandler;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class Player {

    Vector2D screenPos = new Vector2D(SimWindow.WIDTH/2, SimWindow.HEIGHT/2);   public Vector2D getScreenPos() { return screenPos; }
    private Vector2D worldPos = new Vector2D(500, 500);
    private RigidBody2D rb;             public RigidBody2D getRB() { return rb; }
    private InputHandler input;
    private Vector2D velocity;

    //Animation
    private Image sprite;
    private int width, height;        public int getWidth() { return width; } public int getHeight() { return height; }
    private Vector2D offset = new Vector2D(width/2, height/2);       public Vector2D getOffset() { return offset; }
    //Hitbox
    Vector2D[] hitbox;
    private double hWidth, hHeight;
    double scale = SimWindow.SCALE;
    private double moveSpeed = 4;

    public Player(InputHandler input) {
        loadSprites();
        hitbox = new Vector2D[]{
            new Vector2D(-8, -14),
            new Vector2D(7, -14),
            new Vector2D(7, 19),
            new Vector2D(-8, 19)
        };
        hitbox = Math2D.scale(hitbox, SimWindow.SCALE);
        hWidth = (hitbox[1].x-hitbox[0].x);
        hHeight = (hitbox[2].y-hitbox[1].y);
        this.rb = RigidBody2D.CreateBoxBody(worldPos, 1, 0.2, false, hitbox);
        SimWindow.addBodyToWorld(rb);
        this.input = input;
    }

    private void loadSprites() {
        Image base = new Image("\\sprites\\player\\00_base.png");
        sprite = base;
        width = (int)(base.getWidth()*SimWindow.SCALE);
        height = (int)(base.getHeight()*SimWindow.SCALE);
        screenPos = screenPos.subtract(new Vector2D(width/2, height/2));
        //worldPos = worldPos.add(new Vector2D((offset),(offset)));
    }

    public void update() {

        int dx = 0;
        int dy = 0;
        if(input.W_Pressed()){ dy = -1; }
        if(input.S_Pressed()){ dy = 1; }
        if(input.A_Pressed()){ dx = -1; }
        if(input.D_Pressed()){ dx = 1; }
        if(dx != 0 || dy != 0){
            velocity = new Vector2D(dx, dy).normalize().multiply(moveSpeed);
            rb.Move(velocity);
        }

    }

    public void render(GraphicsContext gc, Camera camera) {

        Vector2D worldPos = rb.getPosition();
        if(camera.inView(worldPos)) {
            gc.drawImage(sprite, screenPos.x, screenPos.y, width, height);

            //DEBUG
            // rb.draw(gc, 1, Color.RED);
            gc.setStroke(Color.RED);
            gc.strokeRect(screenPos.x + SimWindow.TILE_SIZE/2, screenPos.y + SimWindow.TILE_SIZE/2, hWidth, hHeight);
        }
    }

}
