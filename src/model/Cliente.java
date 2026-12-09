package model;

public class Cliente extends Persona {
    public Cliente(int id, String nombre, String telefono) {
        super(id, nombre, telefono);
    }

    @Override
    public String mostrarInformacion() {
        return "Cliente: " + getId() + " - " + getNombre()
                + " | Telefono: " + getTelefono();
    }
}
