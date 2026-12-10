package app;

import java.time.LocalDateTime;
import model.Cliente;
import model.Barbero;
import model.Servicio;
import model.Cita;
import repository.ClienteRepository;
import repository.BarberoRepository;
import repository.CitaRepository;

public class Main {
    public static void main(String[] args) {
        ClienteRepository clientes = new ClienteRepository();
        BarberoRepository barberos = new BarberoRepository();
        CitaRepository citas = new CitaRepository();

        // Datos de prueba para comprobar los modelos y repositorios.
        try {
            clientes.guardar(new Cliente(1, "Carlos", "3001234567"));
            barberos.guardar(new Barbero(1, "Andres", "3101234567", "Degradados"));
            Servicio servicio = new Servicio(1, "Corte clasico", 20000, 30);
            LocalDateTime fecha = LocalDateTime.now().toLocalDate()
                    .plusDays(1).atTime(10, 0);
            citas.guardar(new Cita(1, clientes.buscarPorId(1),
                    barberos.buscarPorId(1), servicio, fecha));

            System.out.println("AGENDA BARBERIA - PRUEBA DE REPOSITORIOS");
            System.out.println(clientes.buscarPorId(1).mostrarInformacion());
            System.out.println(barberos.buscarPorId(1).mostrarInformacion());
            System.out.println(servicio);
            for (Cita cita : citas.listar()) {
                System.out.println(cita);
            }
            System.out.println("Total de citas: " + citas.listar().size());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
