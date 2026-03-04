package view;

import java.util.Scanner;

public class PersonajeView {

    private Scanner scanner = new Scanner(System.in);

    public int pedirTipo() {
        System.out.println("Seleccione tipo:");
        System.out.println("1. Guerrero");
        System.out.println("2. Mago");
        return scanner.nextInt();
    }

    public int pedirHabilidad() {
        System.out.println("""
                Seleccione habilidad:
                1. Espadazo
                2. Bola de Fuego
                3. Defensa Escudo
                4. Curación Mágica
                0. Terminar
                """);
        return scanner.nextInt();
    }

    public void mostrar(String mensaje) {
        System.out.println(mensaje);
    }
}