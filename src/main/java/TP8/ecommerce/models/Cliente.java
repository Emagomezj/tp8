package TP8.ecommerce.models;

import TP8.ecommerce.interfaces.Notificable;

public class Cliente implements Notificable {
    private String nombre;
    private String email;

    public Cliente(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    public String getNombre() { return nombre; }
    public String getEmail() { return email; }

    @Override
    public void notificarCambioEstado(String mensaje) {
        // En un sistema real aquí enviaríamos email / push; para TP sólo mostramos por consola
        System.out.println("[Notificación a " + nombre + "] " + mensaje);
    }

    @Override
    public String toString() {
        return nombre + " <" + email + ">";
    }
}