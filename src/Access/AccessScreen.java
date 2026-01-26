package Access;

import Person.*; // Importa User, Employee y Gerente
import java.util.Scanner;
import java.util.ArrayList;

public class AccessScreen {
    // Lista de Person para que acepte tanto Users como Employees y Gerentes
    ArrayList<Person> people = new ArrayList<Person>();
    Scanner sc = new Scanner(System.in);

    public AccessScreen() {
        // Creamos un Gerente por defecto para poder entrar al sistema la primera vez
        // Si no hay nadie en la lista, nunca podríamos loguearnos para registrar a otros.
        people.add(new Gerente("G01", "admin", "Admin123@", "01/01/1980", 1));
    }

    public void menu(){
        int option=0;
        while(option != 2){
            System.out.println("\n--- JAVABANK ACCESS ---");
            System.out.println("1. Log In");
            System.out.println("2. Close Application");

            if(sc.hasNextInt()){
                option = sc.nextInt();
                sc.nextLine(); // Limpiar el buffer
                if(option == 1) login();
            }
        }
    }

    public void login(){
        System.out.println("Enter name: ");
        String name = sc.nextLine();
        Person currentUser = null;

        // Buscamos a la persona en la lista
        for (Person p : people) {
            if(p.name.equalsIgnoreCase(name)){
                currentUser = p;
                break;
            }
        }

        if (currentUser == null){
            System.out.println("User not found.");
            return;
        }

        System.out.println("Enter password: ");
        String pass = sc.nextLine();

        if(pass.equals(currentUser.password)){
            System.out.println("Login successful!");

            // --- AQUÍ SE APLICAN LOS PERMISOS ---
            // Dependiendo de qué "clase" es el objeto, le damos un menú u otro
            if (currentUser instanceof Gerente) {
                menuGerente((Gerente) currentUser);
            } else if (currentUser instanceof Employee) {
                menuEmpleado((Employee) currentUser);
            } else if (currentUser instanceof User) {
                accountMenu((User) currentUser);
            }
        } else {
            System.out.println("Incorrect password.");
        }
    }

    // --- NIVEL 1: PERMISOS DE CLIENTE (USER) ---
    public void accountMenu(User currentUser){
        System.out.println("\n[CLIENT MENU] Hello " + currentUser.name);
        System.out.println("Select Account: ");
        System.out.println("1. View Balance");
        System.out.println("2. Transfer");
        System.out.println("3. Deposit ");
        System.out.println("4. Withdraw");
        System.out.println("5. Recharge SIM");
        System.out.println("6. Log Out");
        // El cliente no tiene opción de registrar a nadie ni crear cuentas
    }

    // --- NIVEL 2: PERMISOS DE EMPLEADO (EMPLEADO) ---
    public void menuEmpleado(Employee currentEmp){
        System.out.println("\n[EMPLOYEE MENU] Hello " + currentEmp.name);
        System.out.println("1. Register New User (Client)");
        System.out.println("2. Create Bank Account for User");
        System.out.println("3. Log Out");

        int choice = sc.nextInt();
        sc.nextLine();
        if(choice == 1) {
            // Como currentEmp es Employee, TIENE el método register()
            User newUser = currentEmp.register();
            people.add(newUser); // Se añade a la lista general
        }
    }

    // --- NIVEL 3: PERMISOS DE GERENTE (GERENTE) ---
    public void menuGerente(Gerente currentGer){
        System.out.println("\n[MANAGER MENU] Hello " + currentGer.name);
        System.out.println("1. Register Client / 2. Delete Account / 3. Log Out");
        // El gerente puede hacer lo que el empleado y más
        int choice = sc.nextInt();
        sc.nextLine();
        if(choice == 1) { // choice = option
            User newUser = currentGer.register();
            people.add(newUser);
        }
    }
}