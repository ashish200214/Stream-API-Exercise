// Write a Java program to count the number of strings in a list that start with a specific letter using streams.

import java.util.Arrays;
import java.util.List;

public class Q5 {
    public static void main(String[] args) {
            List < String > colors = Arrays.asList("Red", "Green", "Blue", "Pink", "Brown");
            
            var nos = colors.stream().filter(str->str.startsWith("B")).count();
            System.err.println(nos);
    }
}
