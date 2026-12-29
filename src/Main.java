package src;

import java.util.Scanner;

import src.model.*;
import src.repository.UserRepository;

public class Main {
    public static void main(String[] args) {
        UserRepository userStorrage = new UserRepository();

        boolean q = true;
        Scanner scanner = new Scanner(System.in);
        while(q == true){
            System.out.println("===== MENU =====\n" + //
                        "\n" + //
                        "1. Login\n" + //
                        "2. Create new account\n" + //
                        "3. Exit");
            int choise = scanner.nextInt();
            scanner.nextLine();
            switch (choise) {
                case 1:
                    System.out.print("Input login: ");
                    String login = scanner.nextLine();
                    System.out.print("Input password: ");
                    String password = scanner.nextLine();
                    if(userStorrage.findRegisterUsers(login, password) == true){
                        System.out.println("Succes!");
                    }
                    else{
                        System.out.println("Oops somthing wrong(");
                    }
                    break;
                case 2:
                    System.out.println("===== REGISTRATION =====\n" + //
                        "Chouse who you will be:\n" + //
                        "1. Client\n" + //
                        "2. Manager\n" + //
                        "3. Developer\n"+
                        "4. Exit");
                        int secondChoise = scanner.nextInt();
                        scanner.nextLine();
                        switch (secondChoise) {
                            case 1:
                                System.out.print("Input Name: ");
                                String nameClient = scanner.nextLine();
                                System.out.print("Input your email: ");
                                String emailClient = scanner.nextLine();
                                System.out.print("Input login: ");
                                String loginClient = scanner.nextLine();
                                System.out.print("Input password: ");
                                String passwordClient = scanner.nextLine();
                                Client client = new Client(nameClient, emailClient, loginClient, passwordClient);
                                userStorrage.createAccount(client);
                                break;
                            case 2:
                                System.out.print("Input Name: ");
                                String nameManager = scanner.nextLine();
                                System.out.print("Input your email: ");
                                String emailManager = scanner.nextLine();
                                System.out.print("Input login: ");
                                String loginManager = scanner.nextLine();
                                System.out.print("Input password: ");
                                String passwordManager = scanner.nextLine();
                                Manager manager = new Manager(nameManager, emailManager, loginManager, passwordManager);
                                userStorrage.createAccount(manager);
                                break;
                            case 3:
                                 System.out.print("Input Name: ");
                                String nameDeveloper = scanner.nextLine();
                                System.out.print("Input your email: ");
                                String emailDeveloper = scanner.nextLine();
                                System.out.print("Input login: ");
                                String loginDeveloper = scanner.nextLine();
                                System.out.print("Input password: ");
                                String passwordDeveloper = scanner.nextLine();
                                Developer developer = new Developer(nameDeveloper, emailDeveloper, loginDeveloper, passwordDeveloper);
                                userStorrage.createAccount(developer);
                                break;
                            case 4:
                                System.out.println("Exit>>>");
                                break;
                            default:
                                System.out.println("Oops, wrong number");
                        }
                    break;
                case 3:
                    System.out.println("Exit>>>");
                    q = false;
                    break;
                default:
                    break;
            }
        }
    }
}
