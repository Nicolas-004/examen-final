package model;

import java.time.LocalDateTime;

public class Cita {
    private final int id;
    private final Cliente cliente;
    private final Barbero barbero;
    private final Servicio servicio;
    private LocalDateTime fechaHora;
    private boolean cancelada;

    public Cita(int id, Cliente cliente, Barbero barbero, Servicio servicio,
                LocalDateTime fechaHora) {
        if (id <= 0 || cliente == null || barbero == null || servicio == null) {
            throw new IllegalArgumentException("Datos de la cita invalidos.");
        }
        this.id = id;
        this.cliente = cliente;
        this.barbero = barbero;
        this.servicio = servicio;
        setFechaHora(fechaHora);
        this.cancelada = false;
    }

    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public Barbero getBarbero() { return barbero; }
    public Servicio getServicio() { return servicio; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public boolean isCancelada() { return cancelada; }

    public LocalDateTime getFechaHoraFin() {
        return fechaHora.plusMinutes(servicio.getDuracionMinutos());
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        if (fechaHora == null) {
            throw new IllegalArgumentException("La fecha y hora son obligatorias.");
        }
        this.fechaHora = fechaHora;
    }

    public void cancelar() {
        cancelada = true;
    }

    @Override
    public String toString() {
        return "Cita " + id + " | Cliente: " + cliente.getNombre()
                + " | Barbero: " + barbero.getNombre()
                + " | Servicio: " + servicio.getNombre()
                + " | Fecha: " + fechaHora.toLocalDate()
                + " | Hora: " + fechaHora.toLocalTime()
                + " | Estado: " + (cancelada ? "Cancelada" : "Agendada");
    }
}
