package Account;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.Serializable;

/**
 * Clase abstracta que representa una cuenta bancaria genérica.
 * Implementa la interfaz Accounting para operaciones contables básicas.
 * Proporciona funcionalidades para crear cuentas, calcular dígitos de control,
 * generar códigos IBAN y gestionar alias de cuentas.
 *
 * @author Scrum5
 */
public abstract class BankAccount implements Accounting, Serializable {

    /**
     * Código de entidad bancaria (4 dígitos).
     */
    public String entity = "9999";

    /**
     * Código de oficina bancaria (4 dígitos).
     */
    public String office = "8888";

    /**
     * Dígitos de control de la cuenta (2 dígitos).
     */
    public String dc = "";

    /**
     * Número de cuenta bancaria (10 dígitos).
     */
    public String accNumber = "";

    /**
     * Código IBAN internacional de la cuenta.
     */
    public String IBAN = "";

    /**
     * Alias personalizado para identificar la cuenta.
     */
    public String accountAlias = "";

    /**
     * Saldo actual de la cuenta.
     */
    public double balance = 0.0;

    /**
     * Contador para nuevas cuentas.
     */
    int numNewAccount = 0;

    /**
     * Lista de cuentas bancarias.
     */
    ArrayList<BankAccount> accounts = new ArrayList<BankAccount>();

    /**
     * Scanner para entrada de datos del usuario.
     */
    Scanner sc = new Scanner(System.in);

    /**
     * Constructor completo para una cuenta bancaria.
     *
     * @param entity       Código de entidad bancaria
     * @param office       Código de oficina bancaria
     * @param accNumber    Número de cuenta bancaria
     * @param dc           Dígitos de control
     * @param IBAN         Código IBAN de la cuenta
     * @param accountAlias Alias personalizado de la cuenta
     */
    public BankAccount(String entity, String office, String accNumber, String dc, String IBAN, String accountAlias) {
        this.entity = entity;
        this.office = office;
        this.accNumber = accNumber;
        this.dc = dc;
        this.IBAN = IBAN;
        this.accountAlias = accountAlias;
        this.balance = 0.0;
    }

    /**
     * Constructor para una cuenta bancaria sin alias personalizado.
     * El alias se genera automáticamente como "Account" seguido del número de cuenta.
     *
     * @param entity    Código de entidad bancaria
     * @param office    Código de oficina bancaria
     * @param accNumber Número de cuenta bancaria
     * @param dc        Dígitos de control
     * @param IBAN      Código IBAN de la cuenta
     */
    public BankAccount(String entity, String office, String accNumber, String dc, String IBAN) {
        this.entity = entity;
        this.office = office;
        this.accNumber = accNumber;
        this.dc = dc;
        this.IBAN = IBAN;
        this.accountAlias = "Account " + accNumber;
        this.balance = 0.0;
    }

    /**
     * Calcula los dígitos de control para una cuenta bancaria española.
     *
     * @param entidad Código de entidad bancaria (4 dígitos)
     * @param oficina Código de oficina bancaria (4 dígitos)
     * @param cuenta  Número de cuenta bancaria (10 dígitos)
     * @return String con los dos dígitos de control calculados
     */
    public static String calcDC(String entidad, String oficina, String cuenta) {
        entidad = String.format("%04d", Integer.parseInt(entidad));
        oficina = String.format("%04d", Integer.parseInt(oficina));
        cuenta = String.format("%010d", Long.parseLong(cuenta));

        int[] w1 = {4, 8, 5, 10, 9, 7, 3, 6};
        int[] w2 = {1, 2, 4, 8, 5, 10, 9, 7, 3, 6};

        String bloque1 = entidad + oficina;
        int suma1 = 0;
        for (int i = 0; i < 8; i++) suma1 += (bloque1.charAt(i) - '0') * w1[i];
        int r1 = suma1 % 11;
        int d1 = 11 - r1;
        if (d1 == 11) d1 = 0;
        else if (d1 == 10) d1 = 1;

        String bloque2 = cuenta;
        int suma2 = 0;
        for (int i = 0; i < 10; i++) suma2 += (bloque2.charAt(i) - '0') * w2[i];
        int r2 = suma2 % 11;
        int d2 = 11 - r2;
        if (d2 == 11) d2 = 0;
        else if (d2 == 10) d2 = 1;

        return "" + d1 + d2;
    }

    /**
     * Calcula el código IBAN para una cuenta bancaria española.
     *
     * @param entity    Código de entidad bancaria (4 dígitos)
     * @param office    Código de oficina bancaria (4 dígitos)
     * @param accNumber Número de cuenta bancaria (10 dígitos)
     * @return String con el código IBAN completo (ES + 2 dígitos de control + 20 dígitos)
     */
    public static String calcIBAN(String entity, String office, String accNumber) {
        String dc = calcDC(entity, office, accNumber);

        entity = String.format("%04d", Integer.parseInt(entity));
        office = String.format("%04d", Integer.parseInt(office));
        accNumber = String.format("%010d", Long.parseLong(accNumber));

        String bban = entity + office + dc + accNumber;

        // ES -> 14 28, más "00"
        String numeric = bban + "142800";

        BigInteger num = new BigInteger(numeric);
        int resto = num.mod(BigInteger.valueOf(97)).intValue();
        int cd = 98 - resto;
        String cdStr = String.format("%02d", cd);

        return "ES" + cdStr + bban;
    }

    /**
     * Crea una nueva cuenta bancaria con los datos proporcionados.
     * Calcula automáticamente los dígitos de control, el IBAN y solicita un alias opcional.
     */
    public void createBankAccount() {
        BankAccount newBankAccount;
        String entity = "", office = "", dc = "", accNumber = "", IBAN = "", alias = "";

        entity = getEntity();
        office = getOffice();

        dc = calcDC(entity, office, accNumber);
        IBAN = calcIBAN(entity, office, accNumber);
        alias = changeAccountAlias();
        System.out.println("Your account has been created");
    }

    /**
     * Permite al usuario asignar un alias personalizado a la cuenta bancaria.
     * Si no se asigna alias, se usará un nombre predeterminado basado en el IBAN.
     *
     * @return String con el alias de la cuenta
     */
    public String changeAccountAlias() {
        String alias = "";
        System.out.println("Do you want to give an alias to your account?");
        String check = sc.nextLine();
        if (check.equalsIgnoreCase("yes") || check.equalsIgnoreCase("si")) {
            System.out.println("Introduce the account alias: ");
            alias = sc.nextLine();
        }
        if (alias.isEmpty()) {
            System.out.println("You have not entered an alias. The account name will default to its number.");
            alias = "Account " + IBAN;
        } else {
            alias = check;
        }
        return alias;
    }

    // Getters y Setters

    /**
     * Obtiene el código de entidad bancaria.
     *
     * @return String con el código de entidad
     */
    public String getEntity() {
        return this.entity;
    }

    /**
     * Obtiene el código de oficina bancaria.
     *
     * @return String con el código de oficina
     */
    public String getOffice() {
        return this.office;
    }

    /**
     * Obtiene los dígitos de control de la cuenta.
     *
     * @return String con los dígitos de control
     */
    public String getDc() {
        return dc;
    }

    /**
     * Obtiene el número de cuenta bancaria.
     *
     * @return String con el número de cuenta
     */
    public String getAccNumber() {
        return accNumber;
    }

    /**
     * Obtiene el código IBAN de la cuenta.
     *
     * @return String con el código IBAN
     */
    public String getIBAN() {
        return IBAN;
    }

    /**
     * Obtiene el saldo actual de la cuenta.
     *
     * @return double con el saldo actual
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Establece los dígitos de control de la cuenta.
     *
     * @param dc Nuevos dígitos de control
     */
    public void setDc(String dc) {
        this.dc = dc;
    }

    /**
     * Establece el número de cuenta bancaria.
     *
     * @param accNumber Nuevo número de cuenta
     */
    public void setAccNumber(String accNumber) {
        this.accNumber = accNumber;
    }

    /**
     * Establece el código IBAN de la cuenta.
     *
     * @param IBAN Nuevo código IBAN
     */
    public void setIBAN(String IBAN) {
        this.IBAN = IBAN;
    }

    /**
     * Establece el alias personalizado de la cuenta.
     *
     * @param accountAlias Nuevo alias de la cuenta
     */
    public void setAccountAlias(String accountAlias) {
        this.accountAlias = accountAlias;
    }

    /**
     * Establece el saldo de la cuenta.
     *
     * @param balance Nuevo saldo de la cuenta
     */
    public void setBalance(double balance) {
        this.balance = balance;
    }
}