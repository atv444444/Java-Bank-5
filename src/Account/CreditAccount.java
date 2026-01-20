package Account;

import Person.User;

/**
 * Clase que representa una cuenta de crédito bancario.
 * Extiende de BankAccount e incluye características específicas
 * como límite de crédito y porcentaje de interés.
 *
 * @author Scrum5
 */
public class CreditAccount extends BankAccount {
    /**
     * Límite de crédito disponible en la cuenta.
     */
    double creditLimit = 0.0;

    /**
     * Porcentaje de interés aplicable al crédito.
     */
    double creditPercentage = 0.0;

    /**
     * Constructor completo para una cuenta de crédito con alias personalizado.
     *
     * @param entity            Código de entidad bancaria
     * @param office            Código de oficina bancaria
     * @param accNumber         Número de cuenta bancaria
     * @param dc                Dígitos de control
     * @param IBAN              Código IBAN de la cuenta
     * @param accountAlias      Alias personalizado de la cuenta
     * @param creditLimit       Límite de crédito disponible
     * @param creditPercentage  Porcentaje de interés del crédito
     */
    public CreditAccount(String entity, String office, String accNumber, String dc,
                         String IBAN, String accountAlias, double creditLimit,
                         double creditPercentage) {
        super(entity, office, accNumber, dc, IBAN, accountAlias);
        this.creditLimit = creditLimit;
        this.creditPercentage = creditPercentage;
    }

    /**
     * Constructor para una cuenta de crédito sin alias personalizado.
     * El alias se genera automáticamente como "Account" seguido del número de cuenta.
     *
     * @param entity            Código de entidad bancaria
     * @param office            Código de oficina bancaria
     * @param accNumber         Número de cuenta bancaria
     * @param dc                Dígitos de control
     * @param IBAN              Código IBAN de la cuenta
     * @param creditLimit       Límite de crédito disponible
     * @param creditPercentage  Porcentaje de interés del crédito
     */
    public CreditAccount(String entity, String office, String accNumber, String dc,
                         String IBAN, double creditLimit, double creditPercentage) {
        super(entity, office, accNumber, dc, IBAN);
        this.creditLimit = creditLimit;
        this.creditPercentage = creditPercentage;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deposit(int amount, BankAccount account) {
        // Implementación pendiente
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void withdraw(int amount, BankAccount account) {
        // Implementación pendiente
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void transfer(double amount, BankAccount account) {
        // Implementación pendiente
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void rechargeSIM(int amount, BankAccount account) {
        // Implementación pendiente
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void selectAccount(User user) {
        // Implementación pendiente
    }
}