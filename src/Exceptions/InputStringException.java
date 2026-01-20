package Exceptions;

/**
 * Excepción personalizada que se lanza cuando se espera una cadena de texto
 * pero se recibe una entrada de otro tipo.
 * Esta excepción es útil para validar entradas de texto en interfaces de usuario.
 *
 * @author Scrum5
 */
public class InputStringException extends java.lang.Exception {

    /**
     * Constructor por defecto que crea una nueva excepción con un mensaje predefinido.
     * El mensaje indica que se esperaba una cadena de texto pero se recibió algo diferente.
     */
    public InputStringException() {
        super("Expected a string, received something different.");
    }
}