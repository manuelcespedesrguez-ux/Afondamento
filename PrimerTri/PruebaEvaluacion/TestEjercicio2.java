package PruebaEvaluacion;

public class TestEjercicio2 {

    public static void main(String[] args) {
        
        System.out.println("Introduce la matriz A");
        int[][] matrizA = Ejercicio2.fillFromKeyboard(2, 2);

        System.out.println("Introduce la matriz B");
        int[][] matrizB = Ejercicio2.fillFromKeyboard(2, 2);

        System.out.println("Introduce la matriz C");
        int[][] matrizC = Ejercicio2.fillFromKeyboard(2, 2);

        int[][] multiAxBxC = Ejercicio2.multiplicar3(matrizA, matrizB, matrizC);

        int[][] multiBxC = Ejercicio2.multiplicar(matrizB, matrizC);
        int[][] multiAxmulti = Ejercicio2.multiplicar(matrizA, multiBxC);

        System.out.println("Este es el resultado de A x B x C señor Wayne: ");
        Ejercicio2.print2DArray(multiAxBxC);

        System.out.println("Este es el resultado de A x (B x C) señor Wayne: ");
        Ejercicio2.print2DArray(multiAxmulti);

        boolean sonIguales = Ejercicio2.matricesIguales(multiAxBxC, multiAxmulti);

        if (sonIguales) {
            System.out.println("Enhorabuena, sí cumplen la propiedad asociativa, como sí cumplen has ganado tu suscripción a CEBEM premium");
        } else {
            System.out.println("No cumplen la propiedad asociativa,tendrás que pagar la cuota porque no son iguales");
        }
    }

}