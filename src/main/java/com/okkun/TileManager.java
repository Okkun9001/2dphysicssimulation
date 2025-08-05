package com.okkun;

import java.util.HashMap;

import com.okkun.physics.Vector2D;
import com.okkun.utilities.Util;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class TileManager {

    private final int TILE_SIZE = SimWindow.TILE_SIZE;
    Camera cam;

    
    int[][] map;
    public HashMap<Integer, Vector2D[]> hitboxes = new HashMap<Integer, Vector2D[]>();
    Tile[][] tiles;
    Image[] tileImages;
    

    public TileManager(Camera cam) {
        this.cam = cam;
        initialize();
    }

    private void initialize() {
        map = Util.loadMapFromFile();
        hitboxes = Util.loadHitBoxesFromCSV("src\\main\\resources\\tileset0_offset.csv");
        initializeTiles();
        tileImages = Util.loadTilesFromSpriteSheet();

    }

    private void initializeTiles() {
        tiles = new Tile[map.length][];
        for(int col = 0; col < map.length; col++){
            tiles[col] = new Tile[map[col].length];
            for(int row = 0; row < map[col].length; row++){
                int tileNum = map[col][row];
                Vector2D[] hitbox = hitboxes.get(tileNum);
                Vector2D pos = new Vector2D(col*TILE_SIZE, row*TILE_SIZE);
                Tile temp = new Tile(pos, tileNum, hitbox);
                tiles[col][row] = temp;
            }
        }
    }

    public void update() {
        
    }

    public void render(GraphicsContext gc) {

        int tileSize = SimWindow.TILE_SIZE;
        
        for(int i = 0; i < tiles.length; i++) {
            for(int j = 0; j < tiles[i].length; j++) {
                Vector2D worldPos = tiles[i][j].worldPos;
                if(cam.inView(worldPos)) {
                    Vector2D screenPos = worldPos.subtract(cam.getOffset());
                    // tiles[i][j].render(gc, screenPos);
                    gc.drawImage(tileImages[map[i][j]], screenPos.x-tileSize/2, screenPos.y-tileSize/2, tileSize, tileSize);
                }
            }
        }
    }
}
