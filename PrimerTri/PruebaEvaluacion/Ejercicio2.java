package PruebaEvaluacion;

import java.util.Scanner;

public class Ejercicio2 {

    static Scanner sc = new Scanner(System.in);

    // funcion que rellena una matriz de enteros desde teclado
    public static int[][] fillFromKeyboard(int rows, int cols) {
        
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

    // Funcion que multplica las matrices 
    public static int[][] multiplicar(int[][] array1, int[][] array2) {

        // comprueba que no haya ninguna vacia
        if (array1 == null || array2 == null || array1.length == 0 || array2.length == 0) {
            throw new IllegalArgumentException("A ver lechuguino que no puede estar vacío ni ser nulo, que sino no me funciona el chollo");
        }

        int filas1 = array1.length;
        int columnas1 = array1[0].length;
        int filas2 = array2.length;
        int columnas2 = array2[0].length;

        // comprueba que el numero de las filas y columnas sean iguales 
        if (columnas1 != filas2) {
            throw new IllegalArgumentException("No se pueden multiplicar, ya que el número de columnas de la primera matriz "
                            + columnas1 + ", debe ser igual al número de filas de la segunda " + filas2);
        }

        int[][] resultado = new int[filas1][columnas2];

        for (int i = 0; i < filas1; i++) {
            for (int j = 0; j < columnas2; j++) {
                for (int k = 0; k < columnas1; k++) {
                    resultado[i][j] += array1[i][k] * array2[k][j];
                }
            }
        }

        return resultado;
    }

    // funcion que multiplica primero la matriz 1 y la 2 y luego a esa se le multplica la 3 y se muesyta el resultado
    public static int[][] multiplicar3(int[][] array1, int[][] array2, int[][] array3) {
        int[][] array12 = multiplicar(array1, array2);
        int[][] resultado = multiplicar(array12, array3);
        return resultado;
    }

    // Funcion que comprueba que sean iguales
    public static boolean matricesIguales (int [][] A, int [][] B) {
       
        // Esto comrpueba q no esten vacias 
        if (A == null || B == null || A.length == 0 || B.length == 0) {
            return false;
        }
        // Esto que sean iguales en dimesiones
        if (A.length != B.length || A[0].length != B[0].length) {
            return false;
        }

        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[0].length; j++) {
                if (A[i][j] != B[i][j]) { // COn este if se comrpeuba que las matrices resultantes sean iguales
                    return false;
                }
            }
        }
        return true;
    }

}
