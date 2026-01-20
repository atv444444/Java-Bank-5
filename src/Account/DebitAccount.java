package Account;

import Exceptions.InputNumberException;
import Person.User;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Clase que representa una cuenta bancaria de débito.
 * Extiende de BankAccount e implementa las operaciones específicas
 * para cuentas de débito, incluyendo depósitos, retiros, transferencias
 * y recargas de tarjetas SIM.
 *
 * @author Scrum5
 */
public class DebitAccount extends BankAccount {

    /**
     * Scanner para entrada de datos del usuario.
     */
    Scanner sc = new Scanner(System.in);

    /**
     * Constructor completo para una cuenta de débito con alias personalizado.
     *
     * @param entity        Código de entidad bancaria
     * @param office        Código de oficina bancaria
     * @param accNumber     Número de cuenta bancaria
     * @param dc            Dígitos de control
     * @param IBAN          Código IBAN de la cuenta
     * @param accountAlias  Alias personalizado de la cuenta
     */
    public DebitAccount(String entity, String office, String accNumber, String dc,
                        String IBAN, String accountAlias) {
        super(entity, office, accNumber, dc, IBAN, accountAlias);
    }

    /**
     * Constructor para una cuenta de débito sin alias personalizado.
     * El alias se genera automáticamente como "Account" seguido del número de cuenta.
     *
     * @param entity        Código de entidad bancaria
     * @param office        Código de oficina bancaria
     * @param accNumber     Número de cuenta bancaria
     * @param dc            Dígitos de control
     * @param IBAN          Código IBAN de la cuenta
     */
    public DebitAccount(String entity, String office, String accNumber, String dc,
                        String IBAN) {
        super(entity, office, accNumber, dc, IBAN);
    }

    /**
     * Realiza un depósito en la cuenta de débito especificada.
     * Incrementa el saldo de la cuenta y muestra el nuevo saldo.
     *
     * @param amount    Cantidad a depositar
     * @param account   Cuenta bancaria en la que se realizará el depósito
     */
    @Override
    public void deposit(int amount, BankAccount account) {
        account.balance += amount;
        System.out.println("Deposited " + amount);
        System.out.println("New Balance: " + account.balance);
    }

    /**
     * Realiza un retiro de la cuenta de débito especificada.
     * Verifica que haya fondos suficientes antes de realizar el retiro.
     *
     * @param amount    Cantidad a retirar
     * @param account   Cuenta bancaria de la que se realizará el retiro
     */
    @Override
    public void withdraw(int amount, BankAccount account) {
        if (account.balance <= 0 || account.balance - amount < 0) {
            System.out.println("Insufficient funds");
        } else {
            account.balance -= amount;
            System.out.println("Operation successful");
            System.out.println("New balance in " + account.accNumber + " is: " + account.balance);
        }
    }

    /**
     * Realiza una transferencia desde la cuenta especificada a otra cuenta.
     * Solicita el número de cuenta destino y el monto a transferir.
     * Verifica que haya fondos suficientes antes de realizar la transferencia.
     *
     * @param amount    Cantidad a transferir (parámetro no utilizado directamente, se pide por teclado)
     * @param account   Cuenta bancaria origen de la transferencia
     */
    @Override
    public void transfer(double amount, BankAccount account) {
        try {
            String sourceAcc = account.accNumber;
            System.out.println("Please enter the destination account number\n");
            String destinationAcc = sc.nextLine();
            System.out.println("Please enter the amount to be transferred (With decimals)\n");
            double ammount = sc.nextDouble();

            if (ammount > account.balance) {
                System.out.println("Insufficient funds");
            } else {
                account.balance -= ammount;
                BankAccount destAcc = null;
                for (int i = 0; i < accounts.size(); i++) {
                    if (accounts.get(i).accNumber.equals(destinationAcc)) {
                        accounts.get(i).balance += ammount;
                        destAcc = accounts.get(i);
                    }
                }
                System.out.println("Operation successful");
                System.out.println("New balance in " + sourceAcc + " is: " + account.balance);
                System.out.println("New balance in " + destinationAcc + " is: " + destAcc.balance);
            }
        } catch (InputMismatchException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Realiza una recarga de tarjeta SIM desde la cuenta especificada.
     * Solicita el número de teléfono destino y valida que tenga 9 dígitos.
     *
     * @param amount    Cantidad a recargar
     * @param account   Cuenta bancaria desde la que se realizará la recarga
     */
    @Override
    public void rechargeSIM(int amount, BankAccount account) {
        System.out.println("Input the destination phone number\n");
        try {
            String number = sc.nextLine();
            while (number.length() != 9) {
                System.out.println("Please enter a valid phone number (9 digits)\n");
                number = sc.nextLine();
            }
            // Nota: Falta implementar la lógica de descuento del monto de la cuenta
        } catch (InputMismatchException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Permite al usuario seleccionar una cuenta de su lista de cuentas bancarias.
     * Muestra un menú con las cuentas disponibles y permite elegir por número.
     *
     * @param user Usuario del cual se seleccionará la cuenta
     */
    @Override
    public void selectAccount(User user) {
        BankAccount foundBankAccount = null;
        System.out.println("Select the account you want to use by typing the number of the option");
        for (int i = 0; i < user.bankAccounts.size(); i++) {
            String aliasBA = user.bankAccounts.get(i).accountAlias;
            System.out.println("Option " + (i + 1) + ": " + aliasBA);
        }
        try {
            int option = sc.nextInt();
            sc.nextLine();
            foundBankAccount = user.bankAccounts.get(option - 1);
            System.out.println("Selected account: " + foundBankAccount.accNumber +
                    " Balance: " + foundBankAccount.balance);
        } catch (InputMismatchException e) {
            System.out.println(e.getMessage());
        }
    }
}