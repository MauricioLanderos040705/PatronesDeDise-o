package builder;

import model.Habilidad;
import model.Personaje;

public interface PersonajeBuilder {

    void construirTipo();
    void construirEstadisticas();
    void agregarHabilidad(Habilidad habilidad);
    Personaje construir();
}
