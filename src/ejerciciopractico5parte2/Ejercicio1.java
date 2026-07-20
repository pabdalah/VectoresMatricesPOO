package ejerciciopractico5parte2;

import javax.swing.JOptionPane;

public class Ejercicio1 {

    public static void ejecutar() {
        Integer tamano = leerTamano();
        if (tamano == null) {
            return;
        }

        int[] vector = new int[tamano];
        for (int i = 0; i < vector.length; i++) {
            Integer valor = leerEntero("Digite el elemento " + (i + 1) + " de " + tamano + ":");
            if (valor == null) {
                return;
            }
            vector[i] = valor;
        }

        String original = vectorComoTexto(vector);
        invertirRango(vector, 0, vector.length / 2 - 1);
        invertirRango(vector, vector.length / 2, vector.length - 1);

        JOptionPane.showMessageDialog(null,
                "Vector original:\n" + original
                + "\n\nVector con cada mitad invertida:\n" + vectorComoTexto(vector),
                "Ejercicio 1",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private static Integer leerTamano() {
        while (true) {
            Integer tamano = leerEntero("Digite el tamaño par del vector:");
            if (tamano == null) {
                return null;
            }
            if (tamano > 0 && tamano % 2 == 0) {
                return tamano;
            }
            JOptionPane.showMessageDialog(null,
                    "El tamaño debe ser un número par mayor que cero.",
                    "Tamaño no válido",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private static Integer leerEntero(String mensaje) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(null, mensaje, "Ejercicio 1",
                    JOptionPane.QUESTION_MESSAGE);
            if (entrada == null) {
                return null;
            }
            try {
                return Integer.parseInt(entrada.trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Debe ingresar un número entero.");
            }
        }
    }

    private static void invertirRango(int[] vector, int inicio, int fin) {
        while (inicio < fin) {
            int temporal = vector[inicio];
            vector[inicio] = vector[fin];
            vector[fin] = temporal;
            inicio++;
            fin--;
        }
    }

    private static String vectorComoTexto(int[] vector) {
        String resultado = "";
        for (int valor : vector) {
            resultado += "[" + valor + "]";
        }
        return resultado;
    }
}
