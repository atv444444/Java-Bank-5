package Account;

import Person.User;

/**
 * Interfaz que define las operaciones contables básicas que pueden realizarse
 * sobre una cuenta bancaria. Las clases que implementen esta interfaz deberán
 * proporcionar la lógica para depósitos, retiros, transferencias y recargas.
 *
 * @author Scrum5
 */
interface Accounting {

    /**
     * Realiza un depósito de una cantidad específica en una cuenta bancaria.
     *
     * @param amount  Cantidad a depositar.
     * @param account Cuenta bancaria en la que se realizará el depósito.
     */
    void deposit(int amount, BankAccount account);

    /**
     * Realiza un retiro de una cantidad específica de una cuenta bancaria.
     *
     * @param amount  Cantidad a retirar.
     * @param account Cuenta bancaria de la que se realizará el retiro.
     */
    void withdraw(int amount, BankAccount account);

    /**
     * Realiza una transferencia de una cantidad específica a otra cuenta bancaria.
     *
     * @param amount  Cantidad a transferir.
     * @param account Cuenta bancaria destino de la transferencia.
     */
    void transfer(double amount, BankAccount account);

    /**
     * Recarga el saldo de una tarjeta SIM con una cantidad específica,
     * debitando el monto de una cuenta bancaria.
     *
     * @param amount  Cantidad a recargar.
     * @param account Cuenta bancaria desde la que se debitará el monto.
     */
    void rechargeSIM(int amount, BankAccount account);

    /**
     * Permite seleccionar una cuenta bancaria de un usuario para realizar operaciones.
     *
     * @param user Usuario del cual se seleccionará la cuenta.
     */
    void selectAccount(User user);
}