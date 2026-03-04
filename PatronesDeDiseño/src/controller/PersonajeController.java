package controller;

import builder.PersonajeBuilder;
import factory.*;
import model.*;
import view.PersonajeView;

public class PersonajeController {

    private PersonajeView view;

    public PersonajeController(PersonajeView view) {
        this.view = view;
    }

    public void iniciar() {

        PersonajeFactory factory;

        int tipo = view.pedirTipo();

        if (tipo == 1) {
            factory = new GuerreroFactory();
        } else {
            factory = new MagoFactory();
        }

        PersonajeBuilder builder = factory.crearBuilder();

        builder.construirTipo();
        builder.construirEstadisticas();

        int opcion;

        do {
            opcion = view.pedirHabilidad();

            switch (opcion) {
                case 1 -> builder.agregarHabilidad(new AtaqueEspada());
                case 2 -> builder.agregarHabilidad(new AtaqueBola());
                case 3 -> builder.agregarHabilidad(new DefensaEscudo());
                case 4 -> builder.agregarHabilidad(new CuracionMagica());
            }

        } while (opcion != 0);

        Personaje personaje = builder.construir();

        view.mostrar(personaje.mostrarFicha());
        personaje.usarHabilidades();
    }
}