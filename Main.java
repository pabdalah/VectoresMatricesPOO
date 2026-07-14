package ejerciciopractico5parte2;
 
import javax.swing.JOptionPane;
 
public class Main {
 
    public static void main(String[] args) {
        ejercicio2();
    }
 
    public static void ejercicio2() {
        // Matrices con valores fijos (se pueden cambiar por otros para probar)
        int[][] A = {
            {4, 7},
            {2, 9}
        };
        int[][] B = {
            {1, 8},
            {5, 3}
        };
 
        // Mostrar las matrices antes del intercambio
        JOptionPane.showMessageDialog(null,
                "Matriz A (antes):\n" + matrizComoTexto(A) +
                "\nMatriz B (antes):\n" + matrizComoTexto(B));
 
        // Buscar el MINIMO de A y su posicion
        int minVal = A[0][0];
        int minFila = 0, minCol = 0;
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[i].length; j++) {
                if (A[i][j] < minVal) {
                    minVal = A[i][j];
                    minFila = i;
                    minCol = j;
                }
            }
        }
 
        // Buscar el MAXIMO de B y su posicion
        int maxVal = B[0][0];
        int maxFila = 0, maxCol = 0;
        for (int i = 0; i < B.length; i++) {
            for (int j = 0; j < B[i].length; j++) {
                if (B[i][j] > maxVal) {
                    maxVal = B[i][j];
                    maxFila = i;
                    maxCol = j;
                }
            }
        }
 
        // Intercambiar
        A[minFila][minCol] = maxVal;
        B[maxFila][maxCol] = minVal;
 
        // Mostrar el resultado
        JOptionPane.showMessageDialog(null,
                "Se intercambia el minimo de A (" + minVal +
                ") con el maximo de B (" + maxVal + ")\n\n" +
                "Matriz A (despues):\n" + matrizComoTexto(A) +
                "\nMatriz B (despues):\n" + matrizComoTexto(B));
    }
 
    // Convierte una matriz en un texto para poder mostrarla en JOptionPane
    public static String matrizComoTexto(int[][] m) {
        String resultado = "";
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                resultado = resultado + m[i][j] + "  ";
            }
            resultado = resultado + "\n";
        }
        return resultado;
    }
}
 