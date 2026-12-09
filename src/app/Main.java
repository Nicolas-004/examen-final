package app;

import model.Cliente;
import model.Barbero;

public class Main {
    public static void main(String[] args) {
        // Prueba inicial de las clases del modelo.
        try {
            Cliente cliente = new Cliente(1, "Carlos", "3001234567");
            Barbero barbero = new Barbero(1, "Andres", "3101234567", "Degradados");
            System.out.println("AGENDA BARBERIA - PRUEBA INICIAL");
            System.out.println(cliente.mostrarInformacion());
            System.out.println(barbero.mostrarInformacion());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
