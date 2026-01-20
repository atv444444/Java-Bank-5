package Access;
import Person.User;

import java.util.Scanner;

import java.util.ArrayList;

/**
 * Clase que gestiona la pantalla de acceso al sistema bancario.
 * Proporciona funcionalidades para el registro de usuarios, inicio de sesión
 * y navegación por los menús principales del sistema.
 *
 * @author Scrum5
 */
public class AccessScreen {
    private ArrayList<User> users = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    // Creamos un dummyUser que solo servirá para llamar al método register
    User dummyUser = new User("", "", "", "");

    public void menu(){
        int option=0;
        while(option!=3){
            System.out.println("Welcome to JavaBank ");
            System.out.println("1. Create Account");
            System.out.println("2. Log In");
            System.out.println("3. Close Application");
            System.out.println("Please enter your numbered choice (1, 2 or 3)");
            option = sc.nextInt();
            sc.nextLine(); // Consumir el salto de línea

            switch (option){
                case 1:
                    User newUser = dummyUser.register();
                    users.add(newUser);
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    System.out.println("Closing application...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

    }
    /**
     * Muestra el menú principal del sistema y gestiona las opciones seleccionadas
     * por el usuario. Permite crear cuentas, iniciar sesión o cerrar la aplicación.
     * El menú se ejecuta en bucle hasta que el usuario selecciona la opción de salir.
     */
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
     */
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

        }


