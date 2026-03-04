import controller.PersonajeController;
import view.PersonajeView;

public class Main {

    public static void main(String[] args) {

        PersonajeView view = new PersonajeView();
        PersonajeController controller = new PersonajeController(view);

        controller.iniciar();
    }
}