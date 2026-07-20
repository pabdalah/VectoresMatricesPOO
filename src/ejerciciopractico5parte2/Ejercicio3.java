package ejerciciopractico5parte2;

import javax.swing.JOptionPane;

public class Ejercicio3 {

    public static void ejecutar() {
        Integer cantidad = leerCantidad();
        if (cantidad == null) {
            return;
        }

        Alumno[] alumnos = new Alumno[cantidad];
        double suma = 0;

        for (int i = 0; i < alumnos.length; i++) {
            String nombre = leerNombre(i + 1);
            if (nombre == null) {
                return;
            }
            Double nota = leerNota(nombre);
            if (nota == null) {
                return;
            }
            alumnos[i] = new Alumno(nombre, nota);
            suma += nota;
        }

        double promedio = suma / alumnos.length;
        String resultado = String.format("Promedio del grupo: %.2f%n%nAlumnos arriba del promedio:%n", promedio);
        boolean hayAlumnos = false;

        for (Alumno alumno : alumnos) {
            if (alumno.getNota() > promedio) {
                resultado += String.format("%s: %.2f%n", alumno.getNombre(), alumno.getNota());
                hayAlumnos = true;
            }
        }

        if (!hayAlumnos) {
            resultado += "Ninguno";
        }

        JOptionPane.showMessageDialog(null, resultado, "Ejercicio 3",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private static Integer leerCantidad() {
        while (true) {
            String entrada = JOptionPane.showInputDialog(null,
                    "Digite la cantidad de alumnos:", "Ejercicio 3",
                    JOptionPane.QUESTION_MESSAGE);
            if (entrada == null) {
                return null;
            }
            try {
                int cantidad = Integer.parseInt(entrada.trim());
                if (cantidad > 0) {
                    return cantidad;
                }
            } catch (NumberFormatException ex) {
                // El mensaje común se muestra abajo.
            }
            JOptionPane.showMessageDialog(null, "La cantidad debe ser un entero mayor que cero.");
        }
    }

    private static String leerNombre(int numero) {
        while (true) {
            String nombre = JOptionPane.showInputDialog(null,
                    "Digite el nombre del alumno " + numero + ":", "Ejercicio 3",
                    JOptionPane.QUESTION_MESSAGE);
            if (nombre == null) {
                return null;
            }
            if (!nombre.trim().isEmpty()) {
                return nombre.trim();
            }
            JOptionPane.showMessageDialog(null, "El nombre no puede quedar vacío.");
        }
    }

    private static Double leerNota(String nombre) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(null,
                    "Digite la nota de " + nombre + ":", "Ejercicio 3",
                    JOptionPane.QUESTION_MESSAGE);
            if (entrada == null) {
                return null;
            }
            try {
                return Double.parseDouble(entrada.trim().replace(',', '.'));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Debe ingresar una nota numérica.");
            }
        }
    }
}
