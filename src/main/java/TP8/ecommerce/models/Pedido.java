package TP8.ecommerce.models;

import TP8.ecommerce.interfaces.Notificable;
import TP8.ecommerce.interfaces.Pagable;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Pedido implements Pagable {
    public enum Estado { CREADO, PAGADO, ENVIADO, CANCELADO }

    private final String id;
    private List<Producto> productos;
    private Estado estado;
    private Cliente cliente;

    public Pedido(Cliente cliente) {
        this.id = UUID.randomUUID().toString();
        this.productos = new ArrayList<>();
        this.estado = Estado.CREADO;
        this.cliente = cliente;
    }

    public String getId() { return id; }
    public List<Producto> getProductos() { return productos; }
    public Estado getEstado() { return estado; }
    public Cliente getCliente() { return cliente; }

    public void agregarProducto(Producto p) {
        productos.add(p);
        notificar("Se agregó el producto: " + p);
    }

    @Override
    public double calcularTotal() {
        return productos.stream().mapToDouble(Producto::calcularTotal).sum();
    }

    public void cambiarEstado(Estado nuevoEstado) {
        this.estado = nuevoEstado;
        notificar("El pedido " + id + " cambió a estado: " + nuevoEstado);
    }

    private void notificar(String mensaje) {
        if (cliente instanceof Notificable) {
            ((Notificable) cliente).notificarCambioEstado(mensaje);
        }
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id='" + id + '\'' +
                ", productos=" + productos +
                ", estado=" + estado +
                ", cliente=" + cliente +
                '}';
    }
}