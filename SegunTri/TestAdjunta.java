package SegunTri;

public class TestAdjunta {
    
    public static void main(String[] args) {
    
        System.out.println("Dame un array 3x3 ");
        
        int[][] matriz = Basicas2.fillFromKeyboard(3, 3);

        Basicas2.print2DArray(matriz);

        System.out.println("La adjunta de la matriz es:");

        int[][] adjunta = Basicas2.adjointAndTranspose(matriz);

        System.out.println("Usando metodo adjointAndTranspose YA TRASPONE!!!!!");
        Basicas2.print2DArray(adjunta);

        System.out.println(" y la inversa es..." );

        double[][] inversa = Basicas2.inverse(matriz);

        Basicas2.print2DArrayDouble(inversa);

        System.out.println("Comprobacion de la inversa multiplicando la matriz por su inversa, debe dar la identidad");

        double[][] identidad = Basicas2.multiplyIntDoubles(matriz, inversa);

        Basicas2.print2DArrayDouble(identidad);


    }

}
