package model;

public abstract class Persona {
    private final int id;
    private String nombre;
    private String telefono;

    public Persona(int id, String nombre, String telefono) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }
        this.id = id;
        setNombre(nombre);
        setTelefono(telefono);
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        this.nombre = nombre.trim();
    }

    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("El telefono debe tener 10 digitos.");
        }
        this.telefono = telefono;
    }

    public abstract String mostrarInformacion();
}
