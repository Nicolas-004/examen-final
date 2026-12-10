package model;

public class Servicio {
    private final int id;
    private final String nombre;
    private final int precio;
    private final int duracionMinutos;

    public Servicio(int id, String nombre, int precio, int duracionMinutos) {
        if (id <= 0 || nombre == null || nombre.trim().isEmpty()
                || precio <= 0 || duracionMinutos <= 0) {
            throw new IllegalArgumentException("Datos del servicio invalidos.");
        }
        this.id = id;
        this.nombre = nombre.trim();
        this.precio = precio;
        this.duracionMinutos = duracionMinutos;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getPrecio() { return precio; }
    public int getDuracionMinutos() { return duracionMinutos; }

    @Override
    public String toString() {
        return id + " - " + nombre + " | $" + precio + " COP | "
                + duracionMinutos + " minutos";
    }
}
