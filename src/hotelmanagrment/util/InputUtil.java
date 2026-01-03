package hotelmanagrment.util;

import java.util.Scanner;

public class InputUtil {
    private static final Scanner scanner = new Scanner(System.in);

    public static int getInt(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.println("❌ Invalid input. Enter a number.");
            scanner.next();
        }
        return scanner.nextInt();
    }

    public static String getString(String message) {
        System.out.print(message);
        return scanner.next();
    }
}
