package Person;

public class Gerente extends Employee {

    public Gerente(String id, String name, String password, String birthDate, int employeeId) {
        // Llama al constructor de Employee
        super(id, name, password, birthDate, employeeId);
    }

}
