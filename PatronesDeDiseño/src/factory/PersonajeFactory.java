package factory;

import builder.PersonajeBuilder;

public abstract class PersonajeFactory {

    public abstract PersonajeBuilder crearBuilder();
}