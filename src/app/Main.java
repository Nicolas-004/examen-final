package app;

import java.time.LocalDateTime;
import model.Cita;
import repository.*;
import service.AgendaService;

public class Main {
    public static void main(String[] args) {
        AgendaService agenda = new AgendaService(new ClienteRepository(),
                new BarberoRepository(), new CitaRepository());
        LocalDateTime fecha = LocalDateTime.now().toLocalDate().plusDays(1).atTime(10, 0);
        System.out.println("AGENDA BARBERIA - PRUEBA DE RESERVAS");
        try {
            agenda.registrarCliente(1, "Carlos", "3001234567");
            agenda.registrarCliente(2, "Luis", "3001234568");
            agenda.registrarBarbero(1, "Andres", "3101234567", "Degradados");
            agenda.agendarCita(1, 1, 1, 1, fecha);
            try {
                agenda.agendarCita(2, 2, 1, 2, fecha.plusMinutes(15));
                throw new IllegalStateException("No se detecto el cruce de horarios.");
            } catch (IllegalArgumentException e) {
                System.out.println("Reserva rechazada: " + e.getMessage());
            }
            agenda.agendarCita(2, 2, 1, 2, fecha.plusMinutes(30));
            agenda.reprogramarCita(2, fecha.plusHours(1));
            agenda.cancelarCita(1);
            for (Cita cita : agenda.listarCitas()) {
                System.out.println(cita);
            }
            System.out.println("Citas activas: " + agenda.contarCitasActivas());
            System.out.println("Ingresos estimados: $" + agenda.calcularIngresosEstimados() + " COP");
            if (agenda.contarCitasActivas() != 1 || agenda.calcularIngresosEstimados() != 25000
                    || !agenda.buscarCita(1).isCancelada()
                    || !agenda.buscarCita(2).getFechaHora().equals(fecha.plusHours(1))) {
                throw new IllegalStateException("Resultado inesperado.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            throw e;
        }
    }
}
