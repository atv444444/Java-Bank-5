
package Data;

import Person.*;
import Account.*;
import java.io.*;
import java.util.*;

/**
 * Clase DataPersistencia para guardar los datos de las personas y las cuentas en ficheros binarios
 *
 * @author Scrum 5
 */
public class DataPersistence {
    private static final String PERSONS_FILE = "person.dat";
    private static final String ACCOUNTS_FILE = "accounts.dat";


    /**
     * Guardamos la lista de las personas y la lista de las cuentas en archivo binario
     */

    public static void savePerson(List<Person> personList) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PERSONS_FILE))) {
            oos.writeObject(PERSONS_FILE);
            System.out.println("Datos guardados en " + PERSONS_FILE);
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    /**
     * Carga la lista de personas desde archivo binario.
     */
    public static List<Person> loadPerson() {
        File file = new File(PERSONS_FILE);
        if (!file.exists()) {
            System.out.println("El archivo " + PERSONS_FILE + " no existe. Creare uno nuevo al guardarlo.");
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(PERSONS_FILE))) {
            return (List<Person>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar el archivo " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Guarda la lista de cuentas en archivo binario.
     */
    public static void saveAccounts(List<BankAccount> accounts) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ACCOUNTS_FILE))) {
            BankAccountList container = new BankAccountList(accounts);
            oos.writeObject(container);
            System.out.println("Datos de las cuentas guardados en: " + ACCOUNTS_FILE);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo de cuentas: " + e.getMessage());
        }
    }

    /**
     * Carga la lista de cuentas desde archivo binario.
     */
    public static List<BankAccount> loadAccounts() {
        File file = new File(ACCOUNTS_FILE);
        if (!file.exists()) {
            System.out.println("El archivo " + ACCOUNTS_FILE + " no existe. Se crea uno nuevo.");
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))){
            Object obj = ois.readObject();
            if (obj instanceof BankAccountList) {
                BankAccountList container = (BankAccountList) obj;
            } else {
                System.out.println("El archivo no tiene una BankAccountList");
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error de carga de archivo de cuentas: " + e.getMessage());
            return new ArrayList<>();
        }
        return List.of();
    }

    /**
     * Carga todos los datos del sistema.
     */
    public static DataContainer loadAllData() {
        List<Person> persons = loadPerson();
        List<BankAccount> accounts = loadAccounts();

        return new DataContainer(persons,accounts);
    }

    /**
     * Contenedor para datos del sistema.
     */
    public static class DataContainer {
        public List<Person> people;
        public List<BankAccount> accounts;

        public DataContainer(List<Person> people, List<BankAccount> accounts) {
            this.people = people;
            this.accounts = accounts;
        }
    }
}
