package kata.kyu_7;

import java.math.BigInteger;

public class LargeSum {
    public static void main(String[] args) {
        System.out.println();
    }

    public static String firstTenDigitsOfSum(String[] numbers) {
        BigInteger sum = BigInteger.ZERO;
        for (String number : numbers) {
            sum = sum.add(new BigInteger(number));
        }
        return sum.toString().substring(0, 10);
    }

}
