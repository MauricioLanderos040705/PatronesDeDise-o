package model;

import java.util.ArrayList;
import java.util.List;

public class Personaje {

    private String tipo;
    private int fuerza;
    private int inteligencia;
    private int velocidad;
    private int resistencia;
    private List<Habilidad> habilidades;

    public Personaje() {
        habilidades = new ArrayList<>();
    }

    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setFuerza(int fuerza) { this.fuerza = fuerza; }
    public void setInteligencia(int inteligencia) { this.inteligencia = inteligencia; }
    public void setVelocidad(int velocidad) { this.velocidad = velocidad; }
    public void setResistencia(int resistencia) { this.resistencia = resistencia; }

    public void agregarHabilidad(Habilidad habilidad) {
        habilidades.add(habilidad);
    }

    public String mostrarFicha() {
        return """
                ===== FICHA DEL PERSONAJE =====
                Tipo: %s
                Fuerza: %d
                Inteligencia: %d
                Velocidad: %d
                Resistencia: %d
                ===============================
                """.formatted(tipo, fuerza, inteligencia, velocidad, resistencia);
    }

    public void usarHabilidades() {
        for (Habilidad h : habilidades) {
            h.usar();
        }
    }
}