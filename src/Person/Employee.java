package Person;

import Account.BankAccount;

import java.time.Year;
import java.util.Scanner;
import java.io.Serializable;

/**
 * Clase que representa a un empleado del sistema bancario.
 * Hereda de la clase Person y añade funcionalidades específicas
 * para empleados, como la creación de cuentas bancarias.
 * Los empleados tienen un ID único generado automáticamente.
 *
 * @author Scrum5
 */
public class Employee extends Person implements Serializable {
    /**
     * Contador estático para generar IDs únicos para cada nuevo empleado.
     * Comienza en 0 para diferenciar de los IDs de usuarios normales.
     */
    public static int id = 0;

    /**
     * ID único del empleado, de tipo final para garantizar inmutabilidad.
     */
    final int employeeId;

    /**
     * Constructor de la clase Employee.
     *
     * @param id Identificador único del empleado en formato de cadena
     * @param name Nombre completo del empleado
     * @param password Contraseña del empleado
     * @param birthDate Fecha de nacimiento del empleado en formato dd/mm/yyyy
     * @param employeeId ID único numérico del empleado
     */
    public Employee(String id, String name, String password, String birthDate, int employeeId) {
        super(name, password, birthDate);
        this.employeeId = employeeId;
    }

    /**
     * Registra un nuevo empleado en el sistema.
     * Solicita al empleado que ingrese sus datos personales, valida la información
     * y crea una nueva instancia de User con un ID único generado automáticamente.
     * NOTA: Este método actualmente devuelve un objeto User en lugar de Employee,
     * lo que puede ser un error de diseño.
     *
     * @return Nueva instancia de User con los datos ingresados
     */
    public User register() {
        Scanner sc = new Scanner(System.in);
        String name, birthdate, password;
        boolean checkP = false, checkD = false;

        // Solicitar nombre del empleado
        System.out.println("Please enter your name and surnames");
        name = sc.nextLine();

        // Solicitar y validar contraseña
        System.out.println("Please enter your password");
        password = sc.nextLine();
        checkP = checkPassword(password);
        while (!checkP) {
            System.out.println("The password you entered is incorrect");
            System.out.println("The password must contain:");
            System.out.println("* 1 uppercase letter");
            System.out.println("* 1 lowercase letter");
            System.out.println("* 1 number");
            System.out.println("* 1 special character");
            password = sc.nextLine();
            checkP = checkPassword(password);
        }

        // Solicitar y validar fecha de nacimiento
        System.out.println("Please enter your birthdate (dd/mm/yyyy)");
        birthdate = sc.nextLine();
        checkD = checkDate(birthdate);
        while (!checkD) {
            System.out.println("The date you entered is incorrect, please try again");
            System.out.println("Remember to use the following format: dd/mm/yyyy");
            birthdate = sc.nextLine();
            checkD = checkDate(birthdate);
        }

        // Generar un nuevo ID único para el empleado
        id += 1;
        String newId = createId(id);

        // Crear el nuevo usuario (empleado)
        User newUser = new User(name, password, birthdate, newId);

        // Mostrar resumen de los datos registrados
        System.out.println("The register process has ended");
        System.out.println("Your data:");
        System.out.println("Name: " + name);
        System.out.println("Birthdate: " + birthdate);
        System.out.println("Password: " + password);
        System.out.println("Id: " + newId);
        return newUser;
    }

    /**
     * Valida que una contraseña cumpla con los requisitos de seguridad.
     * La contraseña debe contener al menos:
     * - Una letra mayúscula
     * - Una letra minúscula
     * - Un número
     * - Un carácter especial
     * - Mínimo 8 caracteres en total
     * - Sin espacios en blanco
     *
     * @param password Contraseña a validar
     * @return true si la contraseña cumple con los requisitos, false en caso contrario
     */
    @Override
    public boolean checkPassword(String password) {
        String pattern = "(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}";
        return password.matches(pattern);
    }

    /**
     * Valida que una fecha esté en el formato correcto y sea una fecha válida.
     * Verifica días según el mes, años bisiestos y rangos de años aceptables.
     *
     * @param date Fecha a validar en formato dd/mm/yyyy
     * @return true si la fecha es válida, false en caso contrario
     */
    @Override
    public boolean checkDate(String date) {
        String regex = "/";
        String[] myArray = date.split(regex);
        int element1 = Integer.parseInt(myArray[0]); // Día
        int element2 = Integer.parseInt(myArray[1]); // Mes
        int element3 = Integer.parseInt(myArray[2]); // Año
        int year = Year.now().getValue(); // Año actual

        // Verificar que el día esté entre 1 y 31
        if (element1 > 32 || element1 < 0) {//check if the day is between 1 and 31
            return false;
        }

        // Verificar meses con 30 días
        if (element2 == 4 || element2 == 6 || element2 == 9 || element2 == 11) {//check if it is a 30-day month
            if (element1 > 30) {
                return false;
            }
        }

        // Verificar febrero (considerando años bisiestos)
        if (element2 == 2) {//check if february
            if (element3 % 4 == 0) { // Año bisiesto
                if (element1 > 29) {//leap year
                    return false;
                }
            } else { // Año no bisiesto
                if (element1 > 28) {
                    return false;
                }
            }
        }

        // Verificar rango del año (entre 1900 y el año actual)
        if (element3 < 1900 || element3 > year) {
            return false;
        }

        return true;
    }

    /**
     * Obtiene el identificador único del empleado en formato de cadena.
     *
     * @return ID del empleado
     */
    public String createId(int id){
        String newId ="";
        for (int i= String.valueOf(id).length(); i < 8; i++){
            newId = "0" + newId;
        }
        return newId;
    }

    /**
     * Crea una nueva cuenta bancaria.
     * Este método está pendiente de implementación.
     *
     * @return Nueva cuenta bancaria (actualmente siempre devuelve null)
     */
    public BankAccount createBankAccount() {
        return null;
    }
}