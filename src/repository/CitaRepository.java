package repository;

import java.util.ArrayList;
import model.Cita;

public class CitaRepository {
    private final ArrayList<Cita> registros = new ArrayList<>();

    public void guardar(Cita registro) {
        if (registro == null) {
            throw new IllegalArgumentException("El registro es obligatorio.");
        }
        if (buscarPorId(registro.getId()) != null) {
            throw new IllegalArgumentException("El ID ya existe.");
        }
        registros.add(registro);
    }

    public Cita buscarPorId(int id) {
        for (Cita registro : registros) {
            if (registro.getId() == id) {
                return registro;
            }
        }
        return null;
    }

    public ArrayList<Cita> listar() {
        return new ArrayList<>(registros);
    }
}
