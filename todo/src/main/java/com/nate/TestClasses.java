package main.java.com.nate;

import java.util.Scanner;

public class TestClasses {
    public static void main(String[] args) {
        InputParser parser = new InputParser();
        InputValidator validator = new InputValidator();
        History calculationHistory = new History();
        String userInput = getInput();
        parser.parseInput(userInput);

        double[] numbers = parser.getNumbers();
        char[] characters = parser.getCharacters();

        Organizer.orderByPedmas(numbers, characters);

        if (!validator.hasValidCharacters(characters, "[+*/-]")) {
            System.err.println("Invalid Operator");
            return;
        }

        for (double num : numbers) {
            if (validator.isFraction(num)) {
                System.out.println(num);
            } else {
                System.out.println((long) num);
            }
        }
        for (char op : characters) {
            System.out.println(op);
        }
        calculationHistory.addToHistory(userInput + " = ");

    }

    public static String getInput() {
        Scanner input = new Scanner(System.in);

        System.out.print("Calculate: ");
        String userInput = input.nextLine();

        input.close();
        return userInput;
    }
}