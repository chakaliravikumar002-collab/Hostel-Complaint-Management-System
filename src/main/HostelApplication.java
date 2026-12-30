package main;

import util.ExceptionUtil;
import java.util.Scanner;
import util.InputUtil;
import util.DatabaseException;

public class HostelApplication {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            StudentMenu studentMenu = new StudentMenu(sc);
            AdminMenu adminMenu = new AdminMenu(sc);
            StaffMenu staffMenu = new StaffMenu(sc);

            boolean running = true;

            while (running) {

                System.out.println("\n===== HOSTEL MANAGEMENT SYSTEM =====");
                System.out.println("1. Student Menu");
                System.out.println("2. Admin Menu");
                System.out.println("3. Staff Menu");
                System.out.println("4. Exit");

                int choice = InputUtil.readInt(
                        sc, "Enter your choice: ");

                try {

                    switch (choice) {

                        case 1:
                            studentMenu.showMenu();
                            break;

                        case 2:
                            adminMenu.showMenu();
                            break;

                        case 3:
                            staffMenu.showMenu();
                            break;

                        case 4:
                            running = false;
                            System.out.println(
                                    "Thank you for using the application.");
                            break;

                        default:
                            System.out.println(
                                    "Invalid choice. Please try again.");
                    }

                } catch (DatabaseException e) {

                	ExceptionUtil.handleDatabaseException(e);
                }
            }
        }
    }
}