package model;

public class Barbero extends Persona {
    private String especialidad;

    public Barbero(int id, String nombre, String telefono, String especialidad) {
        super(id, nombre, telefono);
        setEspecialidad(especialidad);
    }

    public String getEspecialidad() { return especialidad; }

    public void setEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.trim().isEmpty()) {
            throw new IllegalArgumentException("La especialidad es obligatoria.");
        }
        this.especialidad = especialidad.trim();
    }

    @Override
    public String mostrarInformacion() {
        return "Barbero: " + getId() + " - " + getNombre()
                + " | Especialidad: " + especialidad;
    }
}
