package TP8.ecommerce.pagos;

import TP8.ecommerce.interfaces.PagoConDescuento;

public class TarjetaCredito implements PagoConDescuento {
    private String titular;
    private String numeroTarjeta;

    public TarjetaCredito(String titular, String numeroTarjeta) {
        this.titular = titular;
        this.numeroTarjeta = numeroTarjeta;
    }

    @Override
    public boolean procesarPago(double monto) {
        if (monto <= 0) {
            System.out.println("Monto inválido para pago con tarjeta.");
            return false;
        }
        // Simulación simple: siempre acepta si monto>0
        System.out.println("Procesando pago con Tarjeta de " + titular + " por $" + monto);
        return true;
    }

    @Override
    public double aplicarDescuento(double monto, double porcentajeDescuento) {
        if (porcentajeDescuento <= 0) return monto;
        double nuevo = monto * (1 - porcentajeDescuento / 100.0);
        System.out.printf("Se aplicó %.2f%% de descuento. Monto: $%.2f -> $%.2f%n", porcentajeDescuento, monto, nuevo);
        return nuevo;
    }
}
