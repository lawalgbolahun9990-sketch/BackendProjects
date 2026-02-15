// organizes expressions in a defined order
package main.java.com.nate;

public class Organizer {
    int[] numbers;
    char[] operators;
    
    Organizer(int[] numbers, char[] operators){
        this.numbers = numbers;
        this.operators = operators;
    }

    public static void orderByPedmas(double[] numbers, char[] operators){
        char[] pedmasOrder = {'/', '*', '+', '-'};
        double[] orderedNumbers = numbers;
        char[] orderedOperators = operators;

        int chIndex = (numbers[0] == 0) ? 1 : 0;
        int numIndex = chIndex + 1;
        for (int i = 0; i < pedmasOrder.length; i++) {
            for (int j = (numbers[0] == 0) ? 1 : 0; j < operators.length; j++) {
                if (pedmasOrder[i] == operators[j]){
                    // swap
                    char tempC = operators[j];
                    double tempD = numbers[j + 1];

                    operators[j] = operators[chIndex];
                    operators[chIndex++] = tempC;

                    numbers[j + 1] = numbers[numIndex];
                    numbers[numIndex++] = tempD;
                }
            }
        }

        numbers = orderedNumbers;
        operators = orderedOperators;
    }
}
