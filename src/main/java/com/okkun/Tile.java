package com.okkun;

import com.okkun.physics.Math2D;
import com.okkun.physics.RigidBody2D;
import com.okkun.physics.Vector2D;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Tile {
    

    RigidBody2D rb;
    Vector2D worldPos;
    int type;
    Vector2D[] hitbox;

    public Tile(Vector2D pos, int type, Vector2D[] hitbox) {
        this.worldPos = pos;
        this.type = type;
        if(hitbox != null){
            this.hitbox = Math2D.scale(hitbox, SimWindow.SCALE);
            if(hitbox.length == 4) rb = RigidBody2D.CreateBoxBody(pos, 1, 1, true, hitbox);
            else{
                rb = RigidBody2D.CreatePolygonBody(pos, 1, 1, true, hitbox);
            }
            SimWindow.addBodyToWorld(rb);
        }
    }

    public void render(GraphicsContext gc, Vector2D screenPos) {
        if(hitbox == null) return;
        // gc.setFill(Color.WHITE);
        // gc.fillRect(screenPos.x, screenPos.y, 50, 50);
        rb.draw(gc, 1, Color.RED);
    }

    @Override
    public String toString() {
        return "Tile [hitbox=" + hitbox + ", type=" + type + ", worldPos=" + worldPos + "]";
    }
}
