package repository;

import java.util.ArrayList;
import model.Cliente;

public class ClienteRepository {
    private final ArrayList<Cliente> registros = new ArrayList<>();

    public void guardar(Cliente registro) {
        if (registro == null) {
            throw new IllegalArgumentException("El registro es obligatorio.");
        }
        if (buscarPorId(registro.getId()) != null) {
            throw new IllegalArgumentException("El ID ya existe.");
        }
        registros.add(registro);
    }

    public Cliente buscarPorId(int id) {
        for (Cliente registro : registros) {
            if (registro.getId() == id) {
                return registro;
            }
        }
        return null;
    }

    public ArrayList<Cliente> listar() {
        return new ArrayList<>(registros);
    }
}
