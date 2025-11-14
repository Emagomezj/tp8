package TP8;



import TP8.ecommerce.models.Cliente;
import TP8.ecommerce.models.Pedido;
import TP8.ecommerce.models.Producto;
import TP8.ecommerce.pagos.PayPal;
import TP8.ecommerce.pagos.TarjetaCredito;
import TP8.ecommerce.interfaces.Pago;
import TP8.ecommerce.interfaces.PagoConDescuento;
import TP8.exercises.ConversionCadena;
import TP8.exercises.DivisionSegura;
import TP8.exercises.LeerWResources;
import TP8.exceptions.EdadInvalidaException;

import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        System.out.println("PARTE 1: Interfaces - ECOMMERCE");
        probarEcommerce();

        System.out.println("\nPARTE 2: Excepciones");
        probarExcepciones();
    }

    private static void probarEcommerce() {
        Cliente cliente = new Cliente("Ana Perez", "ana@example.com");
        Pedido pedido = new Pedido(cliente);

        Producto p1 = new Producto("Remera", 25.0);
        Producto p2 = new Producto("Libro Java", 48.5);
        pedido.agregarProducto(p1);
        pedido.agregarProducto(p2);

        double totalPedido = pedido.calcularTotal();
        System.out.println("Total del pedido: $" + totalPedido);

        Pago paypal = new PayPal("ana@paypal");
        boolean pagadoPayPal = paypal.procesarPago(totalPedido);
        if (pagadoPayPal) pedido.cambiarEstado(Pedido.Estado.PAGADO);

        PagoConDescuento tarjeta = new TarjetaCredito("Ana Perez", "1234-5678-9012-3456");
        double conDescuento = tarjeta.aplicarDescuento(totalPedido, 10.0); // 10% off
        boolean pagadoTarjeta = tarjeta.procesarPago(conDescuento);
        if (pagadoTarjeta) pedido.cambiarEstado(Pedido.Estado.ENVIADO);

        System.out.println("Pedido final: " + pedido);
    }

    private static void probarExcepciones() {
        System.out.println("División segura (int):");
        try {
            int a = 10;
            int b = 0;
            int res = a / b;
            System.out.println("Resultado int: " + res);
        } catch (ArithmeticException ex) {
            System.out.println("Capturado ArithmeticException: " + ex.getMessage());
        }

        System.out.println("División segura (double) usando helper:");
        Double resDouble = DivisionSegura.dividir(10.0, 0.0);
        System.out.println("Resultado double: " + resDouble);

        System.out.println("\nConversion cadena a int:");
        String valido = "123";
        String invalido = "12a3";
        System.out.println("convertir '" + valido + "' -> " + ConversionCadena.convertirAInt(valido));
        System.out.println("convertir '" + invalido + "' -> " + ConversionCadena.convertirAInt(invalido));

        System.out.println("\nLectura de archivo (archivo inexistente):");
        LeerWResources.mostrarArchivo("archivo_que_no_existe.txt");

        System.out.println("\nExcepción personalizada (EdadInvalidaException):");
        try {
            validarEdad(-5);
        } catch (EdadInvalidaException ex) {
            System.out.println("Capturada EdadInvalidaException: " + ex.getMessage());
        }

        try {
            validarEdad(25);
            System.out.println("Edad 25 válida.");
        } catch (EdadInvalidaException ex) {
            System.out.println("No debería ocurrir.");
        }

        System.out.println("\nTry-with-resources: leer archivo creado temporalmente:");
        String ruta = "archivo_ejemplo.txt";
        try (FileWriter fw = new FileWriter(ruta)) {
            fw.write("Línea 1\nLínea 2\n");
        } catch (IOException e) {
            System.out.println("Error creando archivo de ejemplo: " + e.getMessage());
        }
        LeerWResources.mostrarArchivo(ruta);
    }

    private static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) throw new EdadInvalidaException("Edad inválida: " + edad);
    }
}
