package builder;

import model.Personaje;
import model.Habilidad;

public class GuerreroBuilder implements PersonajeBuilder {

    private Personaje personaje = new Personaje();

    @Override
    public void construirTipo() {
        personaje.setTipo("Guerrero");
    }

    @Override
    public void construirEstadisticas() {
        personaje.setFuerza(10);
        personaje.setInteligencia(2);
        personaje.setVelocidad(8);
        personaje.setResistencia(8);
    }

    @Override
    public void agregarHabilidad(Habilidad habilidad) {
        personaje.agregarHabilidad(habilidad);
    }

    @Override
    public Personaje construir() {
        return personaje;
    }
}