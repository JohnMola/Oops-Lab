package org.example;

import java.util.Scanner;

public class App {

    public int getInput(Scanner scanner, int lowerBound, int upperBound, String prompt, String errorMsg) {
        while (true) {
            System.out.println(prompt);

            if (!scanner.hasNext()) {
                throw new IllegalStateException("No input available (EOF).");
            }

            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                if (value >= lowerBound && value <= upperBound) {
                    return value;
                } else {
                    System.out.println(errorMsg);
                }
            } else {
                scanner.nextLine();
                System.out.println(errorMsg);
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        App app = new App();

        int result = app.getInput(
            scanner,
            10,
            50,
            "Please enter a value between 10 and 50:",
            "Your value is invalid"
        );

        System.out.println("The value chosen by the user is " + result);
        scanner.close();
    }
}
