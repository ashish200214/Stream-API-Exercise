// 7. Find max and min in list using streams

import java.util.Arrays;
import java.util.List;

public class Q7 {
    public static void main(String[] args) {
            List < Integer > nums = Arrays.asList(1, 17, 54, 14, 14, 33, 45, -11);
            var maxNo = nums.stream().mapToInt(n->n).max();
            var minNo = nums.stream().mapToInt(n->n).min();

            System.out.println(maxNo.getAsInt());
            System.out.println(minNo.getAsInt());
    }
}
