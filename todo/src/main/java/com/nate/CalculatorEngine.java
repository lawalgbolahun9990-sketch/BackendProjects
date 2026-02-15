package main.java.com.nate;

public class CalculatorEngine {
    double[] numbers;
    char[] operators;
    
    CalculatorEngine(double[] numbers, char[] operators){
        this.numbers = numbers;
        this.operators = operators;

    }
    public double calculate(){
        double result = numbers[0];
        for (int i = 0; i < operators.length; i++) {
            result = Operations.handleOperations(result, operators[i], numbers[i + 1]);
        }

        return (result);
    }
}
