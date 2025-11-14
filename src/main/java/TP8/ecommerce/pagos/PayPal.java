package TP8.ecommerce.pagos;

import TP8.ecommerce.interfaces.Pago;

public class PayPal implements Pago {
    private String cuenta;

    public PayPal(String cuenta) {
        this.cuenta = cuenta;
    }

    @Override
    public boolean procesarPago(double monto) {
        if (monto <= 0) {
            System.out.println("Monto inválido para PayPal.");
            return false;
        }
        System.out.println("Procesando pago con PayPal (cuenta " + cuenta + ") por $" + monto);
        return true;
    }
}