package com.nate;

public class InputValidator {
    
    InputValidator(){}


    public static boolean hasValidCharacters(char[] characters, String regex){
        for (char c : characters) {
            if (!(c + "").matches(regex))
                return false;
        }

        return true;
    }
    public static boolean hasValidNumbers(double[] numbers){
        // when a double exceeds the capacity of a long,
        // casting the double to the long return exactly max long
        // accepted numbers are below (maxLong - 1)
        for (double d : numbers) {
            if ((long)d > Long.MAX_VALUE - 1)
                return false;
        }
        return true;
    }
    public static boolean isFraction(double num){
        if (num - (long)num > 0)
            return true;
        return false;
    }
}
