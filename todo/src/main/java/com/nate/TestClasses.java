package main.java.com.nate;

import java.util.Scanner;

public class TestClasses {
    public static void main(String[] args) {
        InputParser parser = new InputParser();
        parser.parseInput(getInput());

        double[] numbers = parser.getNumbers();
        char[] characters = parser.getCharacters();

        for (double num : numbers) {
            System.out.println(num);
        }
        for (char op : characters) {
            System.out.println(op);
        }
    }

    public static String getInput() {
        Scanner input = new Scanner(System.in);

        System.out.print("Calculate: ");
        String userInput = input.nextLine();

        input.close();
        return userInput;
    }
}