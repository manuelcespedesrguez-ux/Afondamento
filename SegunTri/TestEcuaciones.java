package SegunTri;

public class TestEcuaciones {
    public static void main(String[] args) {

        System.out.println("dame un array 2x2 : A matriz de coeficientes");
        int[][] coeficientes = Basicas2.fillFromKeyboard(2, 2);
        Basicas2.print2DArray(coeficientes);

        System.out.println("dame una array de constantes b: 2 filas x 1 col:");
        int[][] independientes = Basicas2.fillFromKeyboard(2, 1);

        Basicas2.print2DArray(independientes);

        System.out.println(" la matriz incógnita es... X= A^-1 * b");

        double incognita[] = Basicas2.solveLinearSystem(coeficientes, independientes);
        Basicas2.print2DArrayDouble(incognita);
    }
}