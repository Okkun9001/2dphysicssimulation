package com.okkun.utilities;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import com.okkun.App;
import com.okkun.SimWindow;
import com.okkun.physics.Vector2D;

import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.stage.FileChooser;

public abstract class Util {

    static String defaultMap = "src\\main\\resources\\map0.1.txt";
    static String defaultTiles = "src\\main\\resources\\sprites\\tile_sheet_6x8.png";
    
    private static Path getLoadFilePath(String type){
         
        FileChooser fileChooser = new FileChooser();

        // Set the initial directory
        URL resourceUrl = App.class.getClassLoader().getResource("");
        if (resourceUrl != null) {
            // Convert the URL to a file path
            File resourceFolder = null;
            try {
                resourceFolder = Paths.get(resourceUrl.toURI()).toFile();
            } catch (URISyntaxException e1) {
                e1.printStackTrace();
            }
            if (resourceFolder.exists() && resourceFolder.isDirectory()) {
                fileChooser.setInitialDirectory(resourceFolder);
            }
        }

        // Set extension filters
        switch (type) {
            case "text":
                fileChooser.getExtensionFilters().addAll(
                        new FileChooser.ExtensionFilter("Text Files", "*.txt")
                );
                fileChooser.setTitle("Load Map");
                break;
            case "img":
                fileChooser.getExtensionFilters().addAll(
                        new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg")
                );
                fileChooser.setTitle("Load Tiles");
                break;
            case "csv":
                fileChooser.getExtensionFilters().addAll(
                        new FileChooser.ExtensionFilter("CSV Files", "*.csv")
                );
                fileChooser.setTitle("Load Hitboxes");
                break;
            default:
                break;
        }

        // Show open file dialog
        File selectedFile = fileChooser.showOpenDialog(App.stage);

        if (selectedFile != null) {
            System.out.println("Selected file: " + selectedFile.getAbsolutePath());
            return selectedFile.toPath();
        } else {
            System.out.println("File selection cancelled.");
            return null;
        }
    }

    private static List<String[]> readFile(String filename) throws IOException {
        List<String[]> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] elements = line.split(" ");  // Split by space
                lines.add(elements);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lines;
    }

    public static int[][] loadMapFromFile(){

        Path dir;
        if(defaultMap != null) {
            dir = Paths.get(defaultMap);
        } else {
            dir = getLoadFilePath("text");
        }
        
        System.out.println("Loading map: " + dir.toString());
        List<String[]> lines;
        try {
            lines = Util.readFile(dir.toString());
        } catch (IOException e) {
            e.printStackTrace();
            throw new NullPointerException("Error loading map file");
        }
        int maxCol = lines.get(0).length;

        int[][] map = new int[maxCol][lines.size()];

        int col = 0;
        int row = 0;

        while(col<map.length && row<map[0].length) {
            String[] tokens = lines.get(row);
            while(col<map.length) {
                int tileNum = Integer.parseInt(tokens[col]);
                map[col][row] = tileNum;
                col++;
            }
            if(col == map.length) {
                col = 0;
                row++;
            }
        }

        return map;
    }

    public static HashMap<Integer, Vector2D[]> loadHitBoxesFromCSV(String file) {
        HashMap<Integer, Vector2D[]> tileMap = new HashMap<>();
        double scale = SimWindow.SCALE;

        Path dir;
        if(file != null) {
            dir = Paths.get(file);
        } else {
            dir = getLoadFilePath("csv");
        }

        try (BufferedReader reader = Files.newBufferedReader(dir);
            CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader().withSkipHeaderRecord())) {

            for (CSVRecord csvRecord : csvParser) {
                Integer index = Integer.parseInt(csvRecord.get("Index"));
                String hitboxPoints = csvRecord.get("Hitbox");

                List<Vector2D> hitboxList = Arrays.stream(hitboxPoints.split(";"))
                        .map(pointStr -> {
                            String[] point = pointStr.split(",");
                            return new Vector2D(Integer.parseInt(point[0])*scale, Integer.parseInt(point[1])*scale);
                        })
                        .collect(Collectors.toList());

                tileMap.put(index, hitboxList.toArray(new Vector2D[0]));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        return tileMap;
    }

    public static Image[] loadTilesFromSpriteSheet(){

        Path imgPath;
        if(defaultTiles != null) {
            imgPath = Paths.get(defaultTiles);
        } else{
            imgPath = getLoadFilePath("img");
        }

        int resolution = SimWindow.originalTileSize;
        Image spriteSheet;
        try {
            spriteSheet = new Image(imgPath.toUri().toURL().toString());
        } catch (MalformedURLException e) {
            e.printStackTrace();
            throw new NullPointerException("Error loading spritesheet");
        }

        return sliceSpriteSheet(spriteSheet, resolution);
    }

    private static Image[] sliceSpriteSheet(Image spriteSheet, int resolution) {
        
        int colNum = (int)spriteSheet.getWidth()/resolution;
        int rowNum = (int)spriteSheet.getHeight()/resolution;
        Image[] tiles = new Image[colNum*rowNum];
        PixelReader reader = spriteSheet.getPixelReader();

        for(int i = 0; i < colNum; i++){
            for(int j = 0; j < rowNum; j++){
                int xCoordinate = i*resolution;
                int yCoordinate = j*resolution;

                WritableImage tile = new WritableImage(reader, xCoordinate, yCoordinate, resolution, resolution);
                tiles[i*rowNum + j] = tile;
            }
        }
        return tiles;

    }
}
