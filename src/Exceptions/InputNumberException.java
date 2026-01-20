package Exceptions;

/**
 * Excepción personalizada que se lanza cuando se espera un número
 * pero se recibe una entrada de otro tipo.
 * Esta excepción es útil para validar entradas numéricas en interfaces de usuario.
 *
 * @author Scrum5
 */
public class InputNumberException extends java.lang.Exception {

    /**
     * Constructor por defecto que crea una nueva excepción con un mensaje predefinido.
     * El mensaje indica que se esperaba un número pero se recibió algo diferente.
     */
    public InputNumberException() {
        super("Expected a number, received something different.");
    }
}