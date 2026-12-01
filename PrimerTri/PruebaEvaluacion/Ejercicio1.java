package PruebaEvaluacion;

import java.util.Scanner;

public class Ejercicio1 {

    // funcion que rellena una matriz de enteros desde teclado
    public static int[][] fillFromKeyboard(int rows, int cols) {

        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        int[][] array = new int[rows][cols];
        System.out.println("Añade " + (rows * cols) + " números enteros: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]:");
                array[i][j] = sc.nextInt();
            }
        }
        return array;
    }

    // Funcion que imprime matriz de enteros
    public static void print2DArray(int[][] array) {
        for (int[] row : array) {
            System.out.print("| ");
            for (int elem : row) {
                System.out.print(elem + " ");
            }
            System.out.println("|");
        }
    }

    // funcion que calcula su determinante
    public static int determinant(int[][] array) {
        int rows = array.length;
        int cols = array[0].length;
        if (rows != cols) {
            throw new IllegalArgumentException(
                    "La matriz debe ser cuadrada para calcular el determinante, Macaulay Culkin");
        }
        if (rows == 1) {
            return array[0][0];
        }
        if (rows == 2) {
            return array[0][0] * array[1][1] - array[0][1] * array[1][0];
        }
        int determinant = 0;
        for (int j = 0; j < cols; j++) {
            determinant += Math.pow(-1, j) * array[0][j] * determinant(minor(array, 0, j));
        }
        return determinant;
    }

    // calcula y tambien devuelve el menor complementario para poder calcuilar el
    // determinante de la 4x4
    private static int[][] minor(int[][] array, int row, int col) {
        int rows = array.length;
        int cols = array[0].length;
        int[][] minor = new int[rows - 1][cols - 1];
        for (int i = 0, mi = 0; i < rows; i++) {
            if (i == row)
                continue;
            for (int j = 0, mj = 0; j < cols; j++) {
                if (j == col)
                    continue;
                minor[mi][mj] = array[i][j];
                mj++;
            }
            mi++;
        }
        return minor;
    }

}
