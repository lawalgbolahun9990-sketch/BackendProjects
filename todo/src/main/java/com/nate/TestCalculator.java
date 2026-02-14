package main.java.com.nate;

import java.util.ArrayList;

public class TestCalculator {
    public static void main(String[] args) {
        InputParser parser = new InputParser(".22 + 22 ");

        ArrayList<ArrayList> expressions = parser.parseInput();

        System.out.println(expressions.get(0).get(0));
    }
}