package view;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;
import service.AgendaService;

public class Menu {
    private final AgendaService agenda;
    private final Scanner entrada = new Scanner(System.in);
    private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm")
            .withResolverStyle(ResolverStyle.STRICT);

    public Menu(AgendaService agenda) {
        this.agenda = agenda;
    }

    public void iniciar() {
        int opcion = -1;
        do {
            System.out.println("\n===== AGENDA BARBERIA =====");
            System.out.println("1. Registrar cliente\n2. Registrar barbero\n3. Listar clientes\n4. Listar barberos\n5. Listar servicios\n6. Agendar cita\n7. Listar citas\n8. Reprogramar cita\n9. Cancelar cita\n10. Reporte\n0. Salir");
            if (!entrada.hasNextLine()) break;
            try {
                opcion = entero("Opcion: ");
                switch (opcion) {
                    case 1:
                        agenda.registrarCliente(entero("ID: "), leer("Nombre: "), leer("Telefono: "));
                        System.out.println("Cliente registrado.");
                        break;
                    case 2:
                        agenda.registrarBarbero(entero("ID: "), leer("Nombre: "), leer("Telefono: "), leer("Especialidad: "));
                        System.out.println("Barbero registrado.");
                        break;
                    case 3:
                        agenda.listarClientes().forEach(c -> System.out.println(c.mostrarInformacion()));
                        break;
                    case 4:
                        agenda.listarBarberos().forEach(b -> System.out.println(b.mostrarInformacion()));
                        break;
                    case 5:
                        agenda.listarServicios().forEach(System.out::println);
                        break;
                    case 6:
                        agenda.listarClientes().forEach(c -> System.out.println(c.mostrarInformacion()));
                        agenda.listarBarberos().forEach(b -> System.out.println(b.mostrarInformacion()));
                        agenda.listarServicios().forEach(System.out::println);
                        System.out.println(agenda.agendarCita(entero("ID cita: "), entero("ID cliente: "), entero("ID barbero: "), entero("ID servicio: "), fecha()));
                        break;
                    case 7:
                        agenda.listarCitas().forEach(System.out::println);
                        break;
                    case 8:
                        agenda.reprogramarCita(entero("ID cita: "), fecha());
                        System.out.println("Cita reprogramada.");
                        break;
                    case 9:
                        agenda.cancelarCita(entero("ID cita: "));
                        System.out.println("Cita cancelada.");
                        break;
                    case 10:
                        System.out.println("Citas activas: " + agenda.contarCitasActivas());
                        System.out.println("Ingresos estimados: $" + agenda.calcularIngresosEstimados() + " COP");
                        break;
                    case 0:
                        System.out.println("Hasta pronto.");
                        break;
                    default:
                        System.out.println("Opcion invalida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero valido.");
            } catch (DateTimeParseException e) {
                System.out.println("Fecha invalida. Use AAAA-MM-DD HH:mm.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (java.util.NoSuchElementException e) {
                break;
            }
        } while (opcion != 0);
        entrada.close();
    }

    private String leer(String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }

    private int entero(String mensaje) {
        return Integer.parseInt(leer(mensaje));
    }

    private LocalDateTime fecha() {
        return LocalDateTime.parse(leer("Fecha y hora (AAAA-MM-DD HH:mm): "), formato);
    }
}
