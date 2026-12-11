package app;

import repository.*;
import service.AgendaService;
import view.Menu;

public class Main {
    public static void main(String[] args) {
        AgendaService agenda = new AgendaService(new ClienteRepository(),
                new BarberoRepository(), new CitaRepository());
        new Menu(agenda).iniciar();
    }
}
