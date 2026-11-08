package PruebaEvaluacion;

public class TestEjercicio1 {
    
    public static void main(String[] args) {
        
        int[][] matriz = Ejercicio1.fillFromKeyboard(4, 4);

        System.out.println("Macaulay Culkin has introducido esta matriz 4x4");
        Ejercicio1.print2DArray(matriz);

        int determinante = Ejercicio1.determinant(matriz);

        System.out.println("Macaulay Culkin este es el determinante de la matriz que introduciste: " + determinante);
    }

}
