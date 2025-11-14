package TP8.exercises;

public class ConversionCadena {
    public static Integer convertirAInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException ex) {
            System.out.println("Número inválido: '" + s + "'. Detalle: " + ex.getMessage());
            return null;
        }
    }
}