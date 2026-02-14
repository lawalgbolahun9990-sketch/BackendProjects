// Takes a String of nubers and characters and separate them into an array of their type
package main.java.com.nate;

import java.util.ArrayList;
import java.util.InputMismatchException;

public class InputParser {
    private ArrayList<Double> numbers = new ArrayList<>();
    private ArrayList<Character> characters = new ArrayList<>();

    InputParser(){}

    // convert number to a simpler data type
    public double[] getNumbers(){
        int index = 0;
        double[] numArr = new double[numbers.size()];
        for (double num : numbers) {
            numArr[index++] = num;
        }
        return numArr;
    }
    // comvert characters to a simpler data type
    public char[] getCharacters(){
        int index = 0;
        char[] chArr = new char[characters.size()];
        for (char ch : characters) {
            chArr[index++] = ch;
        }
        return chArr;
    }
    // Converts a given string into an array of number and character type
    // The relationship between a number and a character is such that
    // a number muct come before a character except at last index

    public void parseInput(String str) {
        clearStream();
        str.trim();

        int currIndex = 0;
        int chIndex = currIndex;
        int len = str.length();

        try {
            if (str.isBlank()) throw new InputMismatchException();
            do {
                // ensures that a number comes before a followin sequence of character - number
                if (currIndex == 0){
                    chIndex = getIndexOfCh(str, chIndex);
                    if(chIndex < 0) throw new NumberFormatException();
                    if (chIndex == 0){
                        numbers.add(0.0);
                        currIndex = 1;
                        continue;
                    }
                    numbers.add(Double.parseDouble(str.substring(currIndex, chIndex)));
                    currIndex = chIndex + 1;
                    continue;
                }

                characters.add(str.charAt(chIndex));

                // Find next character
                chIndex = getIndexOfCh(str, currIndex);
                if (chIndex < 0) continue;

                // Parse the digit
                String digitStr = str.substring(currIndex, chIndex);
                digitStr.trim();
                double digit = Double.parseDouble(digitStr);
                numbers.add(digit);
                
                currIndex = (chIndex >= 0) ? chIndex + 1 : currIndex + 1;
            } while (currIndex < len && chIndex >= 0);

            numbers.add(Double.parseDouble(str.substring(currIndex)));

        } catch (NumberFormatException e) {
            clearStream();
            throw new NumberFormatException("Invalid Format");
        }catch (InputMismatchException e){
            clearStream();
            throw new InputMismatchException("Empty String");
        }
    }

    public int getIndexOfCh(String str, int fromIndex) {
        char ch;
        int len = str.length() - 1;
        do {
            if (fromIndex > len) return -1;
            ch = str.charAt(fromIndex++);
        } while (Character.isDigit(ch) || Character.isSpaceChar(ch) || ch == '.');

        return fromIndex - 1;
    }
    public void clearStream(){
        numbers.clear();;
        characters.clear();
    }
}
