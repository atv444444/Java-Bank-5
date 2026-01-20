package Exceptions;

/**
 * Clase de excepción personalizada que extiende de java.lang.Exception.
 * Proporciona una manera de crear excepciones personalizadas con mensajes específicos.
 * Nota: El nombre de la clase es "Exception", lo cual puede causar confusión
 * con la clase Exception estándar de Java. Se recomienda usar nombres más descriptivos
 * como "CustomException" o "MiExcepcion" en implementaciones reales.
 *
 * @author Scrum5
 */
public class Exception extends java.lang.Exception {

    /**
     * Constructor que crea una nueva excepción con un mensaje descriptivo.
     *
     * @param message Mensaje descriptivo del error o condición excepcional
     */
    public Exception(String message) {
        super(message);
    }
}