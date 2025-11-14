package TP8.exercises;

import TP8.utils.FileUtils;

import java.io.IOException;

public class LeerWResources {

    public static void mostrarArchivo(String ruta) {
        try {
            String contenido = FileUtils.leerArchivoConTryWithResources(ruta);
            System.out.println("Contenido del archivo:\n" + contenido);
        } catch (IOException ex) {
            System.out.println("No se pudo leer el archivo: " + ex.getMessage());
        }
    }
}
