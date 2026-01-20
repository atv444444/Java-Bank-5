import Access.AccessScreen;

/**
 * Clase principal que inicia la aplicación JavaBank.
 * Contiene el método main que es el punto de entrada del programa.
 *
 * @author Scrum5
 */
public class Main {
    /**
     * Método principal que inicia la aplicación JavaBank.
     * Crea una instancia de AccessScreen y ejecuta el menú principal.
     *
     * @param args Argumentos de línea de comandos (no utilizados en esta aplicación)
     */
    public static void main(String[] args){
        AccessScreen accessScreen = new AccessScreen();
        accessScreen.menu();
    }
}