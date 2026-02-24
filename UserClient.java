package com.app.client;

import java.util.Scanner;
import com.app.dao.UserDAO;
import com.app.dao.impl.UserDAOImpl;

public class UserClient {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserDAO dao = new UserDAOImpl();

        while (true) {
            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("3. Forgot Password");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    dao.register();
                    break;

                case 2:
                    System.out.print("Enter username: ");
                    String u = sc.next();

                    System.out.print("Enter password: ");
                    String p = sc.next();

                    if (dao.verifyUserNameAndPassword(u, p)) {
                        System.out.println("✅ Login successful!");
                    } else {
                        System.out.println("❌ Invalid username or password");
                    }
                    break;

                case 3:
                    System.out.print("Enter username: ");
                    String name = sc.next();

                    String pass = dao.forgotPassword(name);
                    if (pass != null) {
                        System.out.println("Your password is: " + pass);
                    } else {
                        System.out.println("❌ User not found");
                    }
                    break;

                case 4:
                    System.out.println("Bye!");
                    System.exit(0);
            }
        }
    }
}