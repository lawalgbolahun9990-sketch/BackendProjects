package main.java.com.nate;

public class TestClasses {
    public static void main(String[] args) {
        InputParser parser = new InputParser();
        parser.parseInput("2- 5  2");

        double[] numbers = parser.getNumbers();
        char[] characters = parser.getCharacters();

            for (double num : numbers) {
                System.out.println(num);
            }
            for (char op : characters) {
                System.out.println(op);
            }
    }
}