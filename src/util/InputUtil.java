package util;

import java.util.Scanner;

public class InputUtil {

    private InputUtil() {
    }

    public static int readInt(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            try {

                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter a valid number.");

            }
        }
    }

    public static String readString(Scanner sc, String message) {

        System.out.print(message);

        return sc.nextLine().trim();
    }
}
