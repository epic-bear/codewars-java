package kata.kyu_7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SumOfPowersOf2 {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(powers(10))); // [1, 2, 4, 8]
    }

    public static int[] powers(int n) {
        List<Integer> result = new ArrayList<>();
        int remaining = n;

        while (remaining > 0) {
            int largestPowerOfTwo = Integer.highestOneBit(remaining);
            result.add(largestPowerOfTwo);
            remaining -= largestPowerOfTwo;
        }

        return result.stream().sorted(Integer::compareTo).mapToInt(Integer::intValue).toArray();
    }
}
