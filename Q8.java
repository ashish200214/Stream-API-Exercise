// Write a Java program to find the second smallest and largest elements in a list of integers using streams.

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Q8 {
   public static void main(String[] args) {
        List < Integer > nums = Arrays.asList(1, 17, 54, 14, 14, 33, 45, -11);
        var secondSmallest=nums.stream().distinct().sorted().skip(1).findFirst();
        var secondLargest = nums.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        System.out.println(secondLargest.get());
        System.out.println(secondSmallest.get());
   } 
}
