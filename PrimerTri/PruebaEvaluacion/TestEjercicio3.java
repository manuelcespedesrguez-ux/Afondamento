package PruebaEvaluacion;

public class TestEjercicio3 {
    
    public static void main(String[] args) {
        
        System.out.println("Introduce la matriz 3x3: ");
        int[][] matriz1 = Ejercicio3.fillFromKeyboard(3, 3);

        System.out.println("La traspuesta de la matriz es: ");
        int[][] matrizTraspuesta = Ejercicio3.transpose(matriz1);
        Ejercicio3.print2DArray(matrizTraspuesta);

        if (Ejercicio3.isSymmetric(matriz1)) {
            System.out.println("La matriz es simétrica");
        } else {
            System.out.println("La matriz no es simétrica");
        }

        System.out.println("Y su traza es: " + Ejercicio3.trace(matriz1));

        System.out.println("MUY BIEN sabes teclear 9 números cebemrino");

    }

}
