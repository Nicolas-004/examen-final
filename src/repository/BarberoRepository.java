package repository;

import java.util.ArrayList;
import model.Barbero;

public class BarberoRepository {
    private final ArrayList<Barbero> registros = new ArrayList<>();

    public void guardar(Barbero registro) {
        if (registro == null) {
            throw new IllegalArgumentException("El registro es obligatorio.");
        }
        if (buscarPorId(registro.getId()) != null) {
            throw new IllegalArgumentException("El ID ya existe.");
        }
        registros.add(registro);
    }

    public Barbero buscarPorId(int id) {
        for (Barbero registro : registros) {
            if (registro.getId() == id) {
                return registro;
            }
        }
        return null;
    }

    public ArrayList<Barbero> listar() {
        return new ArrayList<>(registros);
    }
}
