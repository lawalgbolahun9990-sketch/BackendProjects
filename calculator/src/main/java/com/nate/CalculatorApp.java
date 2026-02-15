package com.nate;

import java.util.Scanner;

public class CalculatorApp {
    public static void main(String[] args) {
        InputParser parser = new InputParser();
        String userInput = getInput();
        parser.parseInput(userInput);

        double[] numbers = parser.getNumbers();
        char[] characters = parser.getCharacters();
        validateInput(numbers, characters);
        Organizer.orderByPedmas(numbers, characters);

        CalculatorEngine calculator = new CalculatorEngine(numbers, characters);
        double result = calculator.calculate();

        History calculationHistory = new History();
        calculationHistory.addToHistory(userInput + " = " + result);
        calculationHistory.clearHistory();

        printResult(result);
    }
    public static String getInput() {
        Scanner input = new Scanner(System.in);

        System.out.print("Calculate: ");
        String userInput = input.nextLine();

        input.close();
        return userInput;
    }
    public static void validateInput(double[] numbers, char[] characters){
        if (!InputValidator.hasValidCharacters(characters, new Operations().toString())) {
            System.err.println("Invalid Operator");
            return;
        }
        if(!InputValidator.hasValidNumbers(numbers)){
            System.err.println("Err: Number is too large");
            return;
        }
    }
    public static void printResult(double result){
        System.out.print("Result: ");

        if(InputValidator.isFraction(result)){
            System.out.println(result);
        } else {
            System.out.println((long)result);
        }
    }
}