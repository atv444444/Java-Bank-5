package Data;

import Account.BankAccount;
import Account.BankManager;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase contenedora que encapsula una lista de cuentas bancarias ({@link BankAccount})
 * para garantizar la seguridad de tipos durante el proceso de serialización y deserialización.
 *
 * @author Scrum5
 * @version 1.0
 * @see DataPersistence
 * @see BankAccount
 * @since 1.0
 */

public class BankAccountList implements Serializable {
    // Lista interna de cuentas bancarias
    private List<BankAccount> accounts;

    // Constructor que inicializa la lista vacía de cuentas bancarias para crear contenedores de datos
    public BankAccountList() {
        this.accounts = new ArrayList<>();
    }

    // Constructor para lista de cuentas bancarias existentes
    public BankAccountList(List<BankAccount> accounts) {
        this.accounts = (accounts != null) ? accounts : new ArrayList<>();
    }

    /**
     * Obtiene la lista de cuentas bancarias almacenadas en este contenedor.
     *
     * @return Lista de cuentas bancarias. Nunca retorna {@code null}, pero puede
     *         retornar una lista vacía si no se han añadido cuentas.
     */
    public List<BankAccount> getAccounts() { return accounts; }

    /**
     * Reemplaza la lista actual de cuentas bancarias por una nueva lista.
     *
     * @param accounts Nueva lista de cuentas bancarias.
     *                 Si el parámetro es {@code null}, se establece una lista vacía.
     *
     * <p><strong>Nota:</strong> Este método reemplaza completamente la lista existente.
     * Para agregar cuentas individuales, use {@link #addAccount(BankAccount)}.</p>
     *
     * @see #getAccounts()
     * @see #addAccount(BankAccount)
     */
    public void setAccounts(List<BankAccount> accounts) {
        this.accounts = (accounts != null) ? accounts : new ArrayList<>();
    }

    /**
     * Agrega una cuenta bancaria individual a la lista actual.
     *
     * @param account Cuenta bancaria a agregar.
     */
    public void addAccount(BankAccount account) {
        accounts.add(account);
    }
}
