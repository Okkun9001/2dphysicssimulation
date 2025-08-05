package com.okkun.utilities;
import com.okkun.physics.Vector2D;


public abstract class Converter2D {
    
    public static double[][] toDoubleArray(Vector2D[] vector){
        double[][] result = new double[2][vector.length];
        for(int i = 0; i < vector.length; i++){
            result[0][i] = vector[i].x;
            result[1][i] = vector[i].y;
        }
        return result;
    }

    public static double[][] toDoubleArray(Vector2D[] vector, double scale){
        double[][] result = new double[2][vector.length];
        for(int i = 0; i < vector.length; i++){
            result[0][i] = vector[i].x*scale;
            result[1][i] = vector[i].y*scale;
        }
        return result;
    }

    public static Integer[][] toIntegerArray(int[][] array){
        Integer[][] result = new Integer[array.length][];
        for(int i = 0; i < array.length; i++){
            result[i] = new Integer[array[i].length];
            for(int j = 0; j < array[i].length; j++){
                result[i][j] = array[i][j];
            }
        }
        return result;
    }
}
