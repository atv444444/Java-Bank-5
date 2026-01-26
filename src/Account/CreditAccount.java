package Account;
import java.util.Scanner;
import Person.User;

public class CreditAccount extends BankAccount {
    double creditLimit = 0.0;
    double creditPercentage = 0.0;
    public CreditAccount(String entity, String office, String accNumber, String dc, String IBAN, String accountAlias, double creditLimit, double creditPercentage){
        super(entity, office, accNumber, dc, IBAN, accountAlias);
        this.creditLimit = creditLimit;
        this.creditPercentage = creditPercentage;
    }

    public CreditAccount(String entity, String office, String accNumber, String dc, String IBAN, double creditLimit, double creditPercentage){
        super(entity, office, accNumber, dc, IBAN);
        this.creditLimit = creditLimit;
        this.creditPercentage = creditPercentage;
    }

    @Override
    public void deposit(int amount, BankAccount account) {
        if (amount > 0) {
            account.setBalance(account.getBalance() + amount);
            System.out.println("Successfully deposited " + amount + "€. New balance: " + account.getBalance() + "€");
        } else {
            System.out.println("Invalid amount. Must be greater than 0.");
        }
    }

    @Override
    public void withdraw(int amount, BankAccount account) {
        if (amount > 0 && account.getBalance() >= amount) {
            account.setBalance(account.getBalance() - amount);
            System.out.println("Successfully withdrew " + amount + "€. Remaining balance: " + account.getBalance() + "€");
        } else {
            System.out.println("Transaction failed: Insufficient funds or invalid amount.");
        }
    }

    @Override
    public void transfer(double amount, BankAccount account) {
        if (amount > 0 && account.getBalance() >= amount) {
            account.setBalance(account.getBalance() - amount);
            System.out.println("Transfer of " + amount + "€ sent. New balance: " + account.getBalance() + "€");
        } else {
            System.out.println("Transfer failed: Insufficient funds.");
        }
    }

    @Override
    public void rechargeSIM(int amount, BankAccount account) {
        if (amount >= 5 && account.getBalance() >= amount) {
            account.setBalance(account.getBalance() - amount);
            System.out.println("Mobile top-up successful for " + amount + "€. Balance: " + account.getBalance() + "€");
        } else {
            System.out.println("Recharge failed: Minimum is 5€ and you must have enough balance.");
        }
    }

    @Override
    public void selectAccount(User user) {
        Scanner sc = new Scanner(System.in);

        if (user.bankAccounts == null || user.bankAccounts.isEmpty()) {
            System.out.println("You don't have any bank accounts yet.");
            return;
        }

        System.out.println("\n--- YOUR ACCOUNTS ---");
        for (int i = 0; i < user.bankAccounts.size(); i++) {
            BankAccount acc = user.bankAccounts.get(i);
            System.out.println((i + 1) + ". " + acc.accountAlias + " (IBAN: " + acc.getIBAN() + ") - Balance: " + acc.getBalance() + "€");
        }

        System.out.println("Please select the account number to operate with:");

        int choice = 0;
        try {
            choice = Integer.parseInt(sc.nextLine());
            if (choice > 0 && choice <= user.bankAccounts.size()) {
                BankAccount selected = user.bankAccounts.get(choice - 1);
                System.out.println("Selected: " + selected.accountAlias);
            } else {
                System.out.println("Invalid selection.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }
}
