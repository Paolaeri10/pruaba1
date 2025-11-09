public class simplex {
    public static void main(String[] args){
        System.out.println("\nTabla Simplex:");
        double[][] tabla = null;
        for (double[] fila : tabla) {
            for (double valor : fila) {
                System.out.printf("%8.2f", valor);
            }
            System.out.println(); 
        }
     }
 //(Maxi)//
    /**
     * @param tabla
     */
    public static void simplexMax(double[][] tabla) {
        int filas = tabla.length;
        int columnas = tabla[0].length;

      while (true) {
            int colPivote = 0;
            double min = 0;
            for (int j = 0; j < columnas - 1; j++) {
                if (tabla[filas - 1][j] < min) {
                    min = tabla[filas - 1][j];
                    colPivote = j;
                }
            }
             if (min >= 0) break; // condición 

            int filaPivote = -1;
            double minCociente = Double.MAX_VALUE;
            for (int i = 0; i < filas - 1; i++) {
           if (tabla[i][colPivote] > 0) {
                    double cociente = tabla[i][columnas - 1] / tabla[i][colPivote];
            if (cociente < minCociente) {
                        minCociente = cociente;
                        filaPivote = i;
                    }
                }
                // 3 //
            double pivote = tabla[filaPivote][colPivote];
            for (int j = 0; j < columnas; j++) {
                tabla[filaPivote][j] /= pivote;
            }
        
            for (int i = 0; i < filas; i++) {
                if (i != filaPivote) {
                    double factor = tabla[i][colPivote];
                 for (int j = 0; j < columnas; j++) {
                        tabla[i][j] -= factor * tabla[filaPivote][j];
                    }
                }
            }
                imprimirTabla(tabla);

            }
            System.out.println("\nSolución Óptima (Max): " + tabla[filas - 1][columnas - 1]);
    }

    // s (dualidad)
    public static void simplexMin(double[][] tabla) {
        for (int j = 0; j < tabla[0].length; j++) {
            tabla[tabla.length - 1][j] *= -1;
        }
        simplexMax(tabla);

        System.out.println("==== metodo simplex  ====");
        System.out.println("Ejemplo: Maximizar Z = 3x1 + 2x2 sujeto a:");
        System.out.println("x1 + x2 <= 4");
        System.out.println("x1 <= 2");
        System.out.println("x2 <= 3");
        System.out.println();

        // Tabla simplex inicial:
        
        double[][] tabla = {
            {1, 1, 1, 0, 0, 4},
            {1, 0, 0, 1, 0, 2},
            {0, 1, 0, 0, 1, 3},
            {-3, -2, 0, 0, 0, 0} // función objetivo Z = 3x1 + 2x2
        };

    }
       imprimirTabla(tabla);

        System.out.println("\nElige el método:");
        System.out.println("1. Maximización");
        System.out.println("2. Minimización");
        Object scanner;
        int opcion = scanner.nextInt();

        if (opcion == 1) {
            simplexMax(tabla);
        } else {
            simplexMax(tabla);
        }
    }
    private static void imprimirTabla(double[][] tabla) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'imprimirTabla'");
    }
}

                
