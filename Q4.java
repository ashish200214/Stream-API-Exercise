// Write a Java program to remove all duplicate elements from a list using streams.

import java.util.Arrays;
import java.util.List;

public class Q4 {
    public static void main(String[] args) {
            List < Integer > nums = Arrays.asList(10, 23, 22, 23, 24, 24, 33, 15, 26, 15);
            var uniqueNoList=nums.stream().distinct().toList();
            System.err.println(uniqueNoList);
    }
}
