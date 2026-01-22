package Data;

import Person.Person;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase contenedora para serializar listas de Person de forma segura.
 *
 * @author Scrum5
 * @version 1.0
 * @see Person
 * @see DataPersistence
 */
public class PersonList implements Serializable{
    // Lista de personas almacenadas en este contendor
    private List<Person> persons;
    // Constructor por defecto: Inicializa lista vacía de personas
    public PersonList() {
        this.persons = new ArrayList<>();
    }
    // Constructor: Inicializa lista de personas
    public PersonList(List<Person> persons) {
        this.persons = persons;
    }
    // Obtenemos la lista de personas almacenadas en este contenedor
    public List<Person> getPersons() { return persons; }
    // Reemplazamos la lista actual por una nueva
    public void setPersons(List<Person> persons) {
        this.persons = persons;
    }
    // Agregamos persona a la lista actual
    public void addPerson(Person person){
        persons.add(person);
    }
}
