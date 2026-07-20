package ejerciciopractico5parte2;

import javax.swing.JOptionPane;

public class MenuPrincipal {

    public static void main(String[] args) {
        int opcion;

        do {
            opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    Ejercicio1.ejecutar();
                    break;
                case 2:
                    Ejercicio2.ejecutar();
                    break;
                case 3:
                    Ejercicio3.ejecutar();
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "Programa finalizado.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null,
                            "Seleccione una opción entre 1 y 4.",
                            "Opción no válida",
                            JOptionPane.WARNING_MESSAGE);
            }
        } while (opcion != 4);
    }

    private static int leerOpcion() {
        while (true) {
            String entrada = JOptionPane.showInputDialog(null,
                    "MENÚ DE EJERCICIOS\n\n"
                    + "1. Invertir las mitades de un vector\n"
                    + "2. Intercambiar el mínimo de A con el máximo de B\n"
                    + "3. Calcular el promedio de notas\n"
                    + "4. Salir\n\n"
                    + "Digite una opción:",
                    "Ejercicio práctico 5",
                    JOptionPane.QUESTION_MESSAGE);

            if (entrada == null) {
                return 4;
            }

            try {
                return Integer.parseInt(entrada.trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Debe ingresar un número.",
                        "Dato no válido",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
