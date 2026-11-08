import Biblioteca.Basicas;

public class Test8 {

    public static void main(String[] args) {
        
        int[][] mariovaquerizo = Basicas.fillFromKeyboard(3, 3);
        
        System.out.println("Ingresa la matriz: ");
        Basicas.print2DArray(mariovaquerizo);

        try {
            int resultadini = Basicas.determinant3x3(mariovaquerizo);
            System.out.println("El resultado del determinante es: " + resultadini);
        } catch (IllegalArgumentException error) {
            System.out.println("ERROR: " + error.getMessage());
        }

    }

}