package Person;

/**
 * Clase abstracta que representa a una persona en el sistema bancario.
 * Define los atributos y comportamientos básicos comunes a todos los tipos de personas.
 *
 * @author Scrum5
 */
public abstract class Person {
    /**
     * Nombre completo de la persona.
     */
    public String name = "";

    /**
     * Fecha de nacimiento de la persona en formato dd/mm/yyyy.
     */
    public String birthDate = "";

    /**
     * Contraseña de acceso de la persona.
     */
    public String password = "";

    /**
     * Estado de la cuenta de la persona (activa o inactiva).
     */
    public boolean active = true;

    /**
     * Constructor de la clase Person.
     *
     * @param name Nombre de la persona.
     * @param password Contraseña de la persona.
     * @param birthDate Fecha de nacimiento de la persona.
     */
    public Person(String name, String password, String birthDate) {}

    /**
     * Método abstracto para registrar una nueva persona en el sistema.
     *
     * @return La persona registrada.
     */
    abstract Person register();

    /**
     * Método abstracto para validar una contraseña.
     *
     * @param password Contraseña a validar.
     * @return true si la contraseña es válida, false en caso contrario.
     */
    abstract boolean checkPassword(String password);

    /**
     * Método abstracto para validar una fecha.
     *
     * @param date Fecha a validar en formato dd/mm/yyyy.
     * @return true si la fecha es válida, false en caso contrario.
     */
    abstract boolean checkDate(String date);
}