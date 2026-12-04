package kata.kyu_7;

import java.util.Arrays;

public class SortingTheOddWay {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(sortItOut(new Double[]{11d, 22d, 33d, 44d, 55d, 55d, 90.4, 4d, 78d})));
    }

    public static Double[] sortItOut(Double[] numbers) {
        return Arrays.stream(numbers)
                .sorted((left, right) -> {
                    long leftRoundedDown = (long) Math.floor(left);
                    long rightRoundedDown = (long) Math.floor(right);

                    boolean leftIsOdd = leftRoundedDown % 2 != 0;
                    boolean rightIsOdd = rightRoundedDown % 2 != 0;

                    if (leftIsOdd && rightIsOdd) {
                        return Double.compare(left, right);
                    }

                    if (!leftIsOdd && !rightIsOdd) {
                        return Double.compare(right, left);
                    }

                    return leftIsOdd ? -1 : 1;
                })
                .toArray(Double[]::new);
    }
}
