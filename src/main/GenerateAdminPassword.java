package main;

import java.util.Scanner;
import util.PasswordUtil;

public class GenerateAdminPassword {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter admin password: ");
        String password = sc.nextLine();

        String hashedPassword =
                PasswordUtil.hashPassword(password);

        System.out.println("Generated password hash:");
        System.out.println(hashedPassword);

        sc.close();
    }
}