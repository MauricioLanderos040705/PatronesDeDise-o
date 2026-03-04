package builder;

import model.Personaje;
import model.Habilidad;

public class MagoBuilder implements PersonajeBuilder {

    private Personaje personaje = new Personaje();

    @Override
    public void construirTipo() {
        personaje.setTipo("Mago");
    }

    @Override
    public void construirEstadisticas() {
        personaje.setFuerza(3);
        personaje.setInteligencia(10);
        personaje.setVelocidad(6);
        personaje.setResistencia(6);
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