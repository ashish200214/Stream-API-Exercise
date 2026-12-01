// Write a Java program to sort a list of strings in alphabetical order, ascending and descending using streams.

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Q6 {
   public static void main(String[] args) {
        List < String > colors = Arrays.asList("Red", "Green", "Blue", "Pink", "Brown");

        List<String> abcd=colors.stream().sorted().toList();
        List<String> xyz = colors.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(abcd);
        System.out.println(xyz);
   } 
}
