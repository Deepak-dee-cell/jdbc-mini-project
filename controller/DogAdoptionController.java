package controller;

import java.util.Scanner;

import dao.DogDao;
import dao.PackageDao;
import dao.UserDao;

public class DogAdoptionController {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDao user = new UserDao();
        DogDao dog = new DogDao();
        PackageDao pac = new PackageDao();

        while (true) {
            System.out.println("\n======= DOG ADOPTION CENTER =======");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {

                case 1:
                    System.out.println("Enter name:");
                    String name = sc.nextLine();

                    System.out.println("Enter email:");
                    String email = sc.nextLine();

                    System.out.println("Enter password:");
                    String pass = sc.nextLine();

                    user.registeruser(name, email, pass);
                    break;

                case 2:
                    System.out.println("Enter username:");
                    String uname = sc.nextLine();

                    System.out.println("Enter email:");
                    String loginmail = sc.nextLine();

                    System.out.println("Enter password:");
                    String logpass = sc.nextLine();

                    int userid = user.login(uname, loginmail, logpass);

                    if (userid != -1) {
                        System.out.println("Login successful!");
                        while (true) {
                            System.out.println("\n---- USER MENU ----");
                            System.out.println("1. View Available Dogs");
                            System.out.println("2. Adopt Dog");
                            System.out.println("3. Return Dog");
                            System.out.println("4. Logout");

                            int ch = sc.nextInt();

                            switch (ch) {

                                case 1:
                                    dog.Availabledogs();
                                    break;

                                case 2:
                                    System.out.println("Enter Dog ID:");
                                    int adoptId = sc.nextInt();
                                    pac.adoptDog(userid, adoptId);
                                    break;

                                case 3:
                                    System.out.println("Enter Dog ID:");
                                    int returnId = sc.nextInt();
                                    pac.returndog(userid, returnId);
                                    break;

                                case 4:
                                    System.out.println("Logged out successfully!");
                                    break;

                                default:
                                    System.out.println("Invalid option!");
                            }

                            if (ch == 4) {
                                break;
                            }
                        }

                    } else {
                        System.out.println("Invalid login credentials!");
                    }
                    break;

                case 3:
                    System.out.println("Bye bye!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}