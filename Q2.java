// Write a Java program to convert a list of strings to uppercase or lowercase using streams.

import java.util.Arrays;
import java.util.List;

public class Q2 {
   public static void main(String[] args) {
        List < String > colors = Arrays.asList("RED", "grEEn", "white", "Orange", "pink");
        List<String> upperCasedColors=colors.stream().map(String::toUpperCase).toList();
        System.err.println(upperCasedColors);
   } 
}
