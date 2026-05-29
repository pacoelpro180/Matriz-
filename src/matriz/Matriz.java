package matriz;

public class Matriz {


    public static void main(String[] args) {

        // Matriz A de tamaño 3x3
        double[][] matrizA = {
            {2, 8, 6},
            {7, 8, 6},
            {9, 8, 6}
        };

        // Matriz B de tamaño 3x3
        double[][] matrizB = {
            {1, 8, 9},
            {6, 2, 2},
            {1, 1, 1}
        };

        // SUMA
        System.out.println("--- SUMA ---");
        double[][] suma = sumar(matrizA, matrizB);
        imprimir(suma);

        // RESTA
        System.out.println("--- RESTA ---");
        double[][] resta = restar(matrizA, matrizB);
        imprimir(resta);

        // MULTIPLICACIÓN
        System.out.println("--- MULTIPLICACIÓN ---");
        double[][] multiplicacion = multiplicar(matrizA, matrizB);
        imprimir(multiplicacion);
    }

    
    public static double[][] sumar(double[][] a, double[][] b) {

        int filas = a.length;
        int columnas = a[0].length;

        double[][] res = new double[filas][columnas];

        for (int i = 0; i < filas; i++) {

            for (int j = 0; j < columnas; j++) {

                res[i][j] = a[i][j] + b[i][j];
            }
        }

        return res;
    }

    /**
     * Resta dos matrices.
     */
    public static double[][] restar(double[][] a, double[][] b) {

        int filas = a.length;
        int columnas = a[0].length;

        double[][] res = new double[filas][columnas];

        for (int i = 0; i < filas; i++) {

            for (int j = 0; j < columnas; j++) {

                res[i][j] = a[i][j] - b[i][j];
            }
        }

        return res;
    }

    /**
     * Multiplica dos matrices.
     * @return 
     */
    public static double[][] multiplicar(double[][] a, double[][] b) {

        int filasA = a.length;
        int colsA = a[0].length;
        int colsB = b[0].length;

        double[][] res = new double[filasA][colsB];

        for (int i = 0; i < filasA; i++) {

            for (int j = 0; j < colsB; j++) {

                double acumulador = 0;

                for (int k = 0; k < colsA; k++) {

                    acumulador += a[i][k] * b[k][j];
                }

                res[i][j] = acumulador;
            }
        }

        return res;
    }

    /**
     * Imprime matrices.
     */
    public static void imprimir(double[][] matriz) {

        for (double[] fila : matriz) {

            System.out.print("[ ");

            for (double valor : fila) {

                System.out.print(valor + " ");
            }

            System.out.println("]");
        }
    }
}