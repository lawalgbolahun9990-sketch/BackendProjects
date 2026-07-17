package com.nate;

public class Operations {
    String avaliableOperations = "+*/-";// minus operator must be at start or end in this string pattern because of regex design

    Operations(){}

    public static double add(double n1, double n2){
        return n1 + n2;
    }
    public static double subtract(double n1, double n2){
        return n1 - n2;
    }
    public static double multiply(double n1, double n2){
        return n1 * n2;
    }
    public static double divide(double n1, double n2){
        return n1 / n2;
    }
    public static double handleOperations(double n1, char op, double n2){
        switch (op) {
            case '+': return add(n1, n2);
            case '-': return subtract(n1, n2);
            case '*': return multiply(n1, n2);
            case '/': return divide(n1, n2);
        
            default: throw new IllegalArgumentException("Operator not supported");
        }
    }
    // returns a regex so that it can be used directly
    @Override
    public String toString(){
        return "[" + avaliableOperations + "]";
    }
}
