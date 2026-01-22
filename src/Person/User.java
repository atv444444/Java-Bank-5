package Person;
import Account.BankAccount;
import java.io.Serializable;
import java.time.Year;
import java.util.ArrayList;

/**
 * Clase que representa a un usuario del sistema bancario.
 * Hereda de la clase Person y añade funcionalidades específicas
 * como gestión de cuentas bancarias y validación de credenciales.
 *
 * @author Scrum5
 */
public class User extends Person implements Serializable {
    /**
     * Identificador único del usuario en el sistema.
     */
    public String id = "";
    public ArrayList<BankAccount> bankAccounts = new ArrayList<>();
    /**
     * Constructor de la clase User.
     *
     * @param name Nombre completo del usuario
     * @param password Contraseña del usuario
     * @param birthDate Fecha de nacimiento del usuario en formato dd/mm/yyyy
     * @param id Identificador único del usuario
     */
    public User( String name, String password, String birthDate, String id) {
        super(name, password, birthDate);
        this.active=true;
        this.id = id;
    }

    /**
     * Valida que una fecha esté en el formato correcto y sea una fecha válida.
     * Verifica días según el mes, años bisiestos y rangos de años aceptables.
     *
     * @param date Fecha a validar en formato dd/mm/yyyy
     * @return true si la fecha es válida, false en caso contrario
     */
    @Override
    public boolean checkDate(String date){
        String regex = "/";
        String[] myArray = date.split(regex);
        int element1 = Integer.parseInt(myArray[0]);
        int element2 = Integer.parseInt(myArray[1]);
        int element3 = Integer.parseInt(myArray[2]);
        int year = Year.now().getValue();
        // Verificar que el día esté entre 1 y 31
        if (element1 > 32 || element1 <0){//check if the day is between 1 and 31
            return false;
        }
        if(  element2 == 4 || element2 == 6 || element2 == 9 ||  element2 == 11 ){//check if it is a 30-day month
            if (element1 >30){
                return false;
            }
        }
        // Verificar febrero (considerando años bisiestos)
        if (element2 == 2  ) { //check if february
            if (element3 % 4 == 0) { // año bisiesto
                if (element1 > 29) {//leap year
                    return false;
                }
            } else {
                if (element1 > 28) {//normal year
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
    public boolean checkPassword(String password){ //regex password
        String pattern = "(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}";
        return password.matches(pattern);
    }
}
