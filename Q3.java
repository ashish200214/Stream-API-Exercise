// Write a Java program to calculate the average of a list of integers using streams.


import java.util.Arrays;
import java.util.List;

public class Q3 {
public static void main(String[] args) {
    List < Integer > numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    var evenNoAverage=numbers.stream().filter(n->n%2==0).mapToDouble(n->n).average();
    System.out.println("Even number average : "+evenNoAverage.getAsDouble());

    var oddNoAverage=numbers.stream().filter(n->n%2!=0).mapToDouble(n->n).average();
    System.out.println(oddNoAverage.getAsDouble());
}    
}
