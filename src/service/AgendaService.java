package service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import model.*;
import repository.*;

public class AgendaService {
    private final ClienteRepository clientes;
    private final BarberoRepository barberos;
    private final CitaRepository citas;
    private final ArrayList<Servicio> servicios = new ArrayList<>();

    public AgendaService(ClienteRepository clientes, BarberoRepository barberos,
                         CitaRepository citas) {
        this.clientes = clientes;
        this.barberos = barberos;
        this.citas = citas;
        servicios.add(new Servicio(1, "Corte clasico", 20000, 30));
        servicios.add(new Servicio(2, "Degradado", 25000, 45));
        servicios.add(new Servicio(3, "Barba", 15000, 20));
    }

    public void registrarCliente(int id, String nombre, String telefono) {
        clientes.guardar(new Cliente(id, nombre, telefono));
    }

    public void registrarBarbero(int id, String nombre, String telefono, String especialidad) {
        barberos.guardar(new Barbero(id, nombre, telefono, especialidad));
    }

    public ArrayList<Cliente> listarClientes() { return clientes.listar(); }
    public ArrayList<Barbero> listarBarberos() { return barberos.listar(); }
    public ArrayList<Servicio> listarServicios() { return new ArrayList<>(servicios); }
    public ArrayList<Cita> listarCitas() { return citas.listar(); }

    public Servicio buscarServicio(int id) {
        for (Servicio servicio : servicios) {
            if (servicio.getId() == id) return servicio;
        }
        throw new IllegalArgumentException("Servicio no encontrado.");
    }

    public Cita buscarCita(int id) {
        Cita cita = citas.buscarPorId(id);
        if (cita == null) throw new IllegalArgumentException("Cita no encontrada.");
        return cita;
    }

    public Cita agendarCita(int id, int idCliente, int idBarbero, int idServicio,
                           LocalDateTime fechaHora) {
        Cliente cliente = clientes.buscarPorId(idCliente);
        Barbero barbero = barberos.buscarPorId(idBarbero);
        if (cliente == null) throw new IllegalArgumentException("Cliente no encontrado.");
        if (barbero == null) throw new IllegalArgumentException("Barbero no encontrado.");
        Servicio servicio = buscarServicio(idServicio);
        validarHorario(idCliente, idBarbero, servicio, fechaHora, 0);
        Cita cita = new Cita(id, cliente, barbero, servicio, fechaHora);
        citas.guardar(cita);
        return cita;
    }

    public void reprogramarCita(int id, LocalDateTime nuevaFecha) {
        Cita cita = buscarCita(id);
        validarActiva(cita);
        validarHorario(cita.getCliente().getId(), cita.getBarbero().getId(),
                cita.getServicio(), nuevaFecha, id);
        cita.setFechaHora(nuevaFecha);
    }

    public void cancelarCita(int id) {
        Cita cita = buscarCita(id);
        validarActiva(cita);
        cita.cancelar();
    }

    private void validarActiva(Cita cita) {
        if (cita.isCancelada()) throw new IllegalArgumentException("La cita ya esta cancelada.");
    }

    private void validarHorario(int idCliente, int idBarbero, Servicio servicio,
                                LocalDateTime inicio, int idExcluir) {
        if (inicio == null || !inicio.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("La cita debe tener una fecha y hora futura.");
        }
        LocalDateTime fin = inicio.plusMinutes(servicio.getDuracionMinutos());
        for (Cita cita : citas.listar()) {
            if (cita.isCancelada() || cita.getId() == idExcluir) continue;
            boolean coincide = inicio.isBefore(cita.getFechaHoraFin())
                    && fin.isAfter(cita.getFechaHora());
            if (coincide && cita.getBarbero().getId() == idBarbero) {
                throw new IllegalArgumentException("El barbero tiene una cita en ese horario.");
            }
            if (coincide && cita.getCliente().getId() == idCliente) {
                throw new IllegalArgumentException("El cliente tiene una cita en ese horario.");
            }
        }
    }

    public int contarCitasActivas() {
        int total = 0;
        for (Cita cita : citas.listar()) {
            if (!cita.isCancelada()) total++;
        }
        return total;
    }

    public long calcularIngresosEstimados() {
        long total = 0;
        for (Cita cita : citas.listar()) {
            if (!cita.isCancelada()) total += cita.getServicio().getPrecio();
        }
        return total;
    }
}
