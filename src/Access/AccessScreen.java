package Access;

import Person.*; // Importa User, Employee y Gerente
import java.util.Scanner;
import java.util.ArrayList;

public class AccessScreen {
    // Lista de Person para que acepte tanto Users como Employees y Gerentes
    ArrayList<Person> people = new ArrayList<Person>();
    Scanner sc = new Scanner(System.in);

    public AccessScreen() {
        Data.DataPersistence.DataContainer data = Data.DataPersistence.loadAllData();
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
        System.out.println("1. View Balance / 2. Transfer / 3. Log Out");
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
        if(choice == 1) {
            User newUser = currentGer.register();
            people.add(newUser);
        }
    }
}
    /**
     * Muestra el menú principal del sistema y gestiona las opciones seleccionadas
     * por el usuario. Permite crear cuentas, iniciar sesión o cerrar la aplicación.
     * El menú se ejecuta en bucle hasta que el usuario selecciona la opción de salir.

    public void accountMenu(User currentUser){
        int option=0;
        while(option!=6){
            System.out.println("Welcome " + currentUser.name);
            System.out.println("1. Create BankAccount");
            System.out.println("2. Make a deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer Money");
            System.out.println("5. Recharge SIM card");
            System.out.println("6. Log Out");
            System.out.println("Please enter your numbered choice (1, 2, 3, 4, 5 or 6)");
            option = sc.nextInt();
            sc.nextLine(); // Consumir el salto de línea
            switch (option){
                case 1:
                  //bankAccount  newBA = new bankAccount(dummyBankAccount.getEntity(), dummyBankAccount.getOffice(),  dummyBankAccount.calcDC(), null, null, null);
                    break;
                case 2:
                   // login();
                    break;
                case 3:
                    return;
                case 4:
                    return;
                case 5:
                    return;
                case 6:
                    System.out.println("Logging out...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    /**
     * Gestiona el proceso de autenticación de usuarios.
     * Solicita el ID de usuario y contraseña, valida las credenciales
     * y permite el acceso al sistema si son correctas.
     * Bloquea la cuenta después de tres intentos fallidos de contraseña.

    public void login(){
        System.out.println("Please enter user id: ");
        String id = sc.nextLine();
        User currentUser =  null;

        // Buscar usuario por ID
        for (User user : users) {
            if(user.getId().equals(id)){
                currentUser = user;
                break;
            }
        }
        System.out.println("Has ");
        // Verificar si el usuario existe
        if (currentUser == null){
            System.out.println("Stated id is not found, please enter a valid id");
            return;
        }
        System.out.println("pasado");
        // Verificar si la cuenta está bloqueada
        if(!currentUser.active){
                System.out.println("The account associated with this id is blocked.\n Contact a system admin for more information.");
            }
// Proceso de validación de contraseña con 3 intentos
                int tries = 0;
                while (tries < 3){
                    System.out.println("Please enter password: ");
                    String pass = sc.nextLine();
                    if(pass.equals(currentUser.password)){
                        System.out.println("You have successfully logged in");
                        accountMenu(currentUser);
                        return; // Salir del método login después de iniciar sesión
                    } else{
                        tries++;
                        if(tries == 3) {
                            System.out.println("Wrong password, please try again");
                        } else {
                            System.out.println("You have failed to log in, you account has been blocked.\n Please contact a system admin to resolve this issue.");
                            currentUser.active = false;
                        }
                    }
                }

            }

        }*/


