
//Write a Java program to calculate the average of a list of integers using streams.

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

public class Q1{
    public static void main(String[] args) {
        List < Integer > nums = Arrays.asList(1, 3, 6, 8, 10, 18, 36);
        
        OptionalDouble double1=nums.stream().mapToDouble(n->n).average();
        System.out.println(double1.getAsDouble());
    }
}