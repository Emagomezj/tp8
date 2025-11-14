package TP8.exercises;

public class DivisionSegura {
    public static Double dividir(double a, double b) {
        try {
            return a / b;
        } catch (ArithmeticException ex) {
            System.out.println("Error aritmético: " + ex.getMessage());
            return null;
        }
    }
}