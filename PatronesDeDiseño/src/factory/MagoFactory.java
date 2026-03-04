package factory;

import builder.*;

public class MagoFactory extends PersonajeFactory {

    @Override
    public PersonajeBuilder crearBuilder() {
        return new MagoBuilder();
    }
}