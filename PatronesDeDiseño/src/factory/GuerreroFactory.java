package factory;

import builder.*;

public class GuerreroFactory extends PersonajeFactory {

    @Override
    public PersonajeBuilder crearBuilder() {
        return new GuerreroBuilder();
    }
}