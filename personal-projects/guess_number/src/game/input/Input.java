package game.input;

import java.util.Scanner;

import static java.lang.IO.print;

public class Input {
    private static final Scanner scanner = new Scanner(System.in);

    public static int readInt() {
        while (true) {
            String inputLine = scanner.nextLine().trim();
            try {
                return Integer.parseInt(inputLine);
            } catch (NumberFormatException e) {
                print("That's not a number, please try again: ");
            }
        }
    }

    public static boolean readYesNo() {
        while (true) {
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("yes")) {
                return true;
            }
            if (line.equalsIgnoreCase("no")) {
                return false;
            }
            print("Please answer yes or no: ");
        }


    }
}
